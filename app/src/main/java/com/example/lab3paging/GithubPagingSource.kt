package com.example.lab3paging

import androidx.paging.PagingSource
import androidx.paging.PagingState

class GithubPagingSource(private val apiService: GithubApiService) : PagingSource<Int, GithubRepo>() {

    override fun getRefreshKey(state: PagingState<Int, GithubRepo>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GithubRepo> {
        return try {
            val currentPage = params.key ?: 1
            val response = apiService.getRepos(currentPage, params.loadSize)
            val repos = response.items

            LoadResult.Page(
                data = repos,
                prevKey = if (currentPage == 1) null else currentPage - 1,
                nextKey = if (repos.isEmpty()) null else currentPage + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
