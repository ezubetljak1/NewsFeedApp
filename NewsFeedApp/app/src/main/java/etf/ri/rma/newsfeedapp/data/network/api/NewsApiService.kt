package etf.ri.rma.newsfeedapp.data.network.api


import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

const val NEWS_API_TOKEN = "UjfJSjuLoQyjkPXYqAMn0hZuesykI2JGPwWD9zdP"

data class TopStoriesResponse(
    val meta: Meta,
    val data: List<NewsDto>
)

data class NewsDto(
    val uuid: String,
    val title: String,
    val snippet: String,
    val image_url: String?,
    val published_at: String,
    val source: String,
    val categories: List<String>
)

data class Meta(
    val found: Int,
    val returned: Int,
    val limit: Int,
    val page: Int
)

interface NewsApiService {
    // Top stories by category
    @GET("v1/news/top")
    suspend fun getTopStories(
        @Query("categories") category: String,
        @Query("api_token") token: String = NEWS_API_TOKEN,
        @Query("limit") limit: Int = 3
    ): Response<TopStoriesResponse>

    // Ovog vjerojatno ne trebate, ali ako hoćete "sve vijesti" s endpointa:
    @GET("v1/news/all")
    suspend fun getAllNewsRemote(
        @Query("api_token") token: String = NEWS_API_TOKEN
    ): Response<TopStoriesResponse>

    // Similar stories — query param, ne path param!
    @GET("v1/news/similar/{uuid}")
    suspend fun getSimilarNews(
        @Path("uuid") uuid: String,
        @Query("api_token") token: String = NEWS_API_TOKEN,
        @Query("limit") limit: Int = 2
    ): Response<TopStoriesResponse>
}
