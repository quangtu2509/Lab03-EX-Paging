package com.example.lab3paging

import retrofit2.http.GET
import retrofit2.http.Query

interface GithubApiService {
    @GET("search/repositories?sort=stars")
    suspend fun getRepos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
        @Query("q") query: String = "android"
    ): GithubSearchResponse

    companion object {
        private const val BASE_URL = "https://api.github.com/"

        fun create(): GithubApiService {
            return retrofit2.Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
                .build()
                .create(GithubApiService::class.java)
        }
    }
}

data class GithubSearchResponse(
    val items: List<GithubRepo>
)
