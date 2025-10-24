package etf.ri.rma.newsfeedapp.data.network
// data/NewsDAO.kt

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import etf.ri.rma.newsfeedapp.data.ImageRepository.imageDao
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.SavedNewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.UUID
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.data.network.utils.NetworkUtils
import kotlinx.coroutines.runBlocking


class NewsDAO(private val api: NewsApiService, private val localDao: SavedNewsDAO, private val networkUtils: NetworkUtils) {
    private val allStories: SnapshotStateList<NewsItem> = mutableStateListOf()
    private val lastFetchTime = mutableMapOf<String, Long>()
    private val mutex = Mutex()
    private val outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy").withZone(ZoneId.systemDefault())


    init {
        runBlocking {
            val saved = localDao.allNews()
            allStories.addAll(saved)
        }
        // 1) Zatim inicijalni statički podaci
        allStories.addAll(NewsData.getAllNews())
    }

    private val lastFeaturedByCategory = mutableMapOf<String, List<String>>()

    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> = mutex.withLock {
        return if (!networkUtils.isConnected()) {
            val items = localDao.getNewsWithCategory(category).toMutableList()
            items.forEachIndexed { index, item ->
                item.isFeatured = index < 3
                allStories.removeAll{it.uuid == item.uuid}
                allStories.add(0, item)
            }
            lastFeaturedByCategory[category] = items.take(3).map { it.uuid }
            lastFetchTime[category] = Instant.now().toEpochMilli()

            items
        } else{
            val now = Instant.now().toEpochMilli()
            val last = lastFetchTime[category] ?: 0L

            // Ako je unutar 30s, uzmi iz cache-a
            if (now - last < 30_000) {
                // 1) ukloni sve featured oznake
                allStories.forEach { it.isFeatured = false }

                // 2) dohvatimo UUID-eve posljednje trojke
                val uuids = lastFeaturedByCategory[category].orEmpty()

                // 3) označi ih kao featured
                allStories.forEach { if (it.uuid in uuids) it.isFeatured = true }

                // 4) premjesti ih na vrh, u istom redoslijedu
                uuids.forEach { id ->
                    val idx = allStories.indexOfFirst { it.uuid == id }
                    if (idx >= 0) {
                        val itm = allStories.removeAt(idx)
                        allStories.add(0, itm)
                    }
                }

                // 5) vrati te stavke
                return uuids.mapNotNull { id -> allStories.find { it.uuid == id } }
            }

            // --- fresh fetch ---
            val resp = api.getTopStories(category)
            if (!resp.isSuccessful) throw Exception("Error ${resp.code()}")

            // 1) poništi sve stare featured oznake
            allStories.forEach { it.isFeatured = false }

            // 2) mapiraj i ubaci prve 3 na vrh
            val fetched = resp.body()!!.data.map { dto ->
                val formattedDate = outputFormatter.format(Instant.parse(dto.published_at))
                NewsItem(
                    uuid = dto.uuid,
                    title = dto.title,
                    snippet = dto.snippet,
                    imageUrl = dto.image_url,
                    category = category,
                    isFeatured = true,
                    source = dto.source,
                    publishedDate = formattedDate,
                    imageTags = arrayListOf()
                ).also { item ->
                    // izbriši postojeći ako postoji i dodaj na početak
                    allStories.removeAll { it.uuid == item.uuid }
                    allStories.add(0, item)
                    if (localDao.saveNews(item)) {
                        val id = localDao.getNewsEntityByUuid(item.uuid)!!.id
                        val tags = imageDao.getTags(item.imageUrl.orEmpty())
                        localDao.addTags(tags, id)
                    }
                }
            }.take(3)

            // 3) zapamti njihovu trojku po UUID-evima
            lastFeaturedByCategory[category] = fetched.map { it.uuid }
            // 4) spremi vrijeme fetch-a
            lastFetchTime[category] = now

            return fetched
        }
    }


    fun getAllStories(): SnapshotStateList<NewsItem> = allStories

    suspend fun getSimilarStories(uuid: String): List<NewsItem> = mutex.withLock {
        // 1. Validiraj UUID
        return if (!networkUtils.isConnected()) {
            val news = allStories.find { it.uuid == uuid } ?: return emptyList()
            val tagValues: List<String> = news.imageTags.map { it.value }
            localDao.getSimilarNews(tagValues)
        } else {
            try {
                UUID.fromString(uuid)
            } catch (_: Exception) {
                throw InvalidUUIDException("UUID nije validan")
            }

            val newsItem = allStories.find { uuid == it.uuid }

            // 2. Pozovi API
            val resp = api.getSimilarNews(uuid)
            if (!resp.isSuccessful) {
                throw Exception("Error ${resp.code()}")
            }

            // 3. Mapiraj DTO-e na NewsItem
            val fetched = resp.body()
                ?.data
                .orEmpty()
                .map { dto ->
                    val formattedDate = outputFormatter.format(Instant.parse(dto.published_at))
                    NewsItem(
                        uuid = dto.uuid,
                        title = dto.title,
                        snippet = dto.snippet,
                        imageUrl = dto.image_url,
                        // kategorija valjda treba biti ipak prva u nizu ako je similar
                        category = dto.categories.firstOrNull()
                            .orEmpty(),//newsItem?.category ?: dto.categories.firstOrNull().orEmpty(),
                        source = dto.source,
                        publishedDate = formattedDate
                    )
                }

            // 4. Ubaci u allStories (ako već ne postoje)
            fetched.forEach { item ->
                if (allStories.none { it.uuid == item.uuid }) {
                    allStories.add(item)
                    if (localDao.saveNews(item)) {
                        val id = localDao.getNewsEntityByUuid(item.uuid)!!.id
                        val tags = imageDao.getTags(item.imageUrl.orEmpty())
                        localDao.addTags(tags, id)
                    }
                }
            }

            // 5. Vrati listu sličnih
            return fetched
        }
    }
}
