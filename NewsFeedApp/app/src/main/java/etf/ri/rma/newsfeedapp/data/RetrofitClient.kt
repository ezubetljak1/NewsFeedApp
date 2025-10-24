package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import okhttp3.Credentials
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    val newsApi: NewsApiService by lazy {
        val logging = HttpLoggingInterceptor()
            .setLevel(HttpLoggingInterceptor.Level.BODY)
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        Retrofit.Builder()
            .baseUrl("https://api.thenewsapi.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApiService::class.java)
    }
    val imageApi: ImagaApiService by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // Tvoji Imagga API podaci:
        val apiKey = "acc_6606c140d726141"
        val apiSecret = "c729acb73645972f0a5834734d9540b5"
        // Basic <base64(apiKey:apiSecret)>
        val authToken = Credentials.basic(apiKey, apiSecret)

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor { chain ->
                val newReq = chain.request()
                    .newBuilder()
                    .addHeader("Authorization", authToken)
                    .build()
                chain.proceed(newReq)
            }
            .build()

        Retrofit.Builder()
            .baseUrl("https://api.imagga.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ImagaApiService::class.java)
    }
}