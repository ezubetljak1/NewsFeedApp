package etf.ri.rma.newsfeedapp.data.network.api

// ImagaApiService.kt

import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

data class ImageTagsResponse(
    @SerializedName("result") val result: TagResult
)

data class TagResult(
    @SerializedName("tags") val tags: List<TagObject>
)

data class TagObject(
    @SerializedName("confidence") val confidence: Double,
    // tag je objekt sa jezičnim ključevima
    @SerializedName("tag") val tag: Map<String, String>
)

interface ImagaApiService {
    @GET("v2/tags")
    suspend fun getImageTags(
        @Query("image_url") imageUrl: String
    ): Response<ImageTagsResponse>
}
