package etf.ri.rma.newsfeedapp.data.network
// ImagaDAO.kt

import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidImageURLException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ImagaDAO() {
    private lateinit var api: ImagaApiService
    private val cache = mutableMapOf<String, List<String>>()
    private val mutex = Mutex()

    fun setApiService(service: ImagaApiService){
        api = service
    }

    constructor(api: ImagaApiService) : this(){
        setApiService(api)
    }
    suspend fun getTags(imageURL: String): List<String> = mutex.withLock {
        if (!imageURL.startsWith("http")) throw InvalidImageURLException("URL slike nije validan")
        cache[imageURL]?.let { return it }

        val resp = api.getImageTags(imageURL)
        if (resp.isSuccessful) {
            // za svaki TagObject uzmi sve vrijednosti iz tag map-e
            val tags = resp.body()
                ?.result
                ?.tags
                .orEmpty()
                .flatMap { it.tag.values }    // uzmi sve stringove
                .distinct()                   // izbaci duplikate
            cache[imageURL] = tags
            return tags
        } else {
            throw Exception("Error ${resp.code()}")
        }
    }
}
