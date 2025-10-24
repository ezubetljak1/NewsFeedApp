package etf.ri.rma.newsfeedapp.data

import android.database.sqlite.SQLiteConstraintException
import android.util.Log
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import etf.ri.rma.newsfeedapp.data.local.entity.NewsEntity
import etf.ri.rma.newsfeedapp.data.local.entity.NewsTagsCrossRef
import etf.ri.rma.newsfeedapp.data.local.entity.NewsWithTags
import etf.ri.rma.newsfeedapp.data.local.entity.TagEntity
import etf.ri.rma.newsfeedapp.model.NewsItem
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date

private val outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy").withZone(ZoneId.systemDefault())


@Dao
interface SavedNewsDAO{
    @Query("SELECT COUNT(*) FROM News WHERE uuid = :uuid")
    suspend fun countByUuid(uuid: String): Int

  @Transaction
    suspend fun saveNews(item: NewsItem): Boolean {
        // Don't insert if a news with this UUID already exists
        if (getNewsEntityByUuid(item.uuid) != null) return false
        // Otherwise, attempt to insert and return success
        val newId = insertNews(item.toEntity())
        return newId > 0
    }

    @Query("SELECT * FROM News WHERE uuid = :uuid LIMIT 1")
    suspend fun getNewsEntityByUuid(uuid: String): NewsEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNews(news: NewsEntity): Long

    @Transaction
    @Query("SELECT * FROM News")
    suspend fun loadAllNewsWithTags(): List<NewsWithTags>

    suspend fun allNews(): List<NewsItem> =
        loadAllNewsWithTags().map { it.toNewsItem() }

    @Transaction
    @Query("SELECT * FROM News WHERE category = :category")
    suspend fun loadNewsByCategory(category: String): List<NewsWithTags>

    suspend fun getNewsWithCategory(category: String): List<NewsItem> =
        loadNewsByCategory(category).map { it.toNewsItem() }

    @Transaction
    suspend fun addTags(tags: List<String>, newsId: Int): Int{
        var newCount = 0
        tags.forEach { value ->
            val existingTag = getTagByValue(value)
            val tagId = existingTag?.id ?: run{
                newCount++
                insertTag(TagEntity(value = value)).toInt()
            }
            insertCrossRef(NewsTagsCrossRef(newsId = newsId, tagId = tagId))
        }
        return newCount
    }

    @Query("SELECT * FROM Tags WHERE value = :value LIMIT 1")
    suspend fun getTagByValue(value: String): TagEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTag(tag: TagEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCrossRef(ref: NewsTagsCrossRef)

    @Query("""
        SELECT T.value FROM Tags T
        INNER JOIN NewsTags NT ON T.id = NT.tagId
        WHERE NT.newsId = :newsId
    """)
    suspend fun getTags(newsId: Int): List<String>

    @Transaction
    suspend fun getSimilarNews(tags: List<String>): List<NewsItem>{
        if (tags.isEmpty()) return emptyList()
        return loadAllNewsWithTags()
            .map { it.toNewsItem() }
            .filter { item -> item.imageTags.any { it.value in tags } && !item.imageTags.all{ it.value in tags } }
            .sortedByDescending {
                LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
            }
            .take(2)

    }
}

fun NewsItem.toEntity(): NewsEntity {
    val localDate = LocalDate.parse(this.publishedDate, outputFormatter)
    val instant = localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()

    return NewsEntity(
        uuid = uuid,
        title = title,
        snippet = snippet,
        imageUrl = imageUrl,
        publishedDate = instant.toEpochMilli(),
        category = category,
        source = source
    )
}

fun NewsWithTags.toNewsItem(): NewsItem {
        // dobiješ datum iz baze:
        val date = Date(news.publishedDate)
        // formatiraš u “dd-MM-yyyy”:
        val formatted = outputFormatter.format(date.toInstant())
        return NewsItem(
            uuid          = news.uuid,
            title         = news.title,
            snippet       = news.snippet,
            imageUrl      = news.imageUrl,
            publishedDate = formatted,
            category      = news.category,
            imageTags     = ArrayList<TagEntity>(tags),
            source        = news.source
        )
    }