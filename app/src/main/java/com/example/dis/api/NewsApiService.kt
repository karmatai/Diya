package com.example.dis.api

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Data classes for API response mapping
data class NewsApiArticle(
    val title: String?,
    val author: String?,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val content: String?
)

data class NewsResponse(
    val status: String?,
    val totalResults: Int?,
    val articles: List<NewsApiArticle>
)

data class GNewsArticle(
    val title: String?,
    val description: String?,
    val content: String?,
    val url: String?,
    val image: String?,
    val publishedAt: String?,
    val source: GNewsSource?
)

data class GNewsSource(
    val name: String?,
    val url: String?
)

data class GNewsResponse(
    val totalArticles: Int?,
    val articles: List<GNewsArticle>
)

// Retrofit Service Interface
interface NewsApiService {
    @GET("top-headlines")
    suspend fun getHeadlines(
        @Query("country") country: String = "us",
        @Query("pageSize") pageSize: Int = 20,
        @Query("apiKey") apiKey: String
    ): NewsResponse

    @GET("everything")
    suspend fun searchEverything(
        @Query("q") query: String,
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("apiKey") apiKey: String
    ): NewsResponse
}

interface GNewsApiService {
    @GET("top-headlines")
    suspend fun getHeadlines(
        @Query("apikey") apiKey: String,
        @Query("country") country: String = "us",
        @Query("max") pageSize: Int = 10
    ): GNewsResponse

    @GET("search")
    suspend fun searchEverything(
        @Query("q") query: String,
        @Query("apikey") apiKey: String,
        @Query("max") pageSize: Int = 10
    ): GNewsResponse
}


