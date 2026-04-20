package com.example.lab3paging

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import kotlinx.coroutines.flow.Flow

class GithubViewModel : ViewModel() {
    private val apiService = GithubApiService.create()

    val repoPagingFlow: Flow<PagingData<GithubRepo>> = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false),
        pagingSourceFactory = { GithubPagingSource(apiService) }
    ).flow.cachedIn(viewModelScope)
}
