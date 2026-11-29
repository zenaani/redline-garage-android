package com.zenaani.redlinegarage.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zenaani.redlinegarage.data.repository.BrandRepository
import com.zenaani.redlinegarage.ui.home.ContentState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val SearchDebounceMs = 350L

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: BrandRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChange(newQuery: String) {
        searchJob?.cancel()

        val trimmed = newQuery.trim()
        if (trimmed.isEmpty()) {
            _uiState.value = SearchUiState(query = newQuery)
            return
        }

        _uiState.update {
            it.copy(
                query = newQuery,
                searchState = ContentState.Loading,
            )
        }

        searchJob = viewModelScope.launch {
            delay(SearchDebounceMs)
            executeSearch(trimmed)
        }
    }

    fun onClearQuery() {
        searchJob?.cancel()
        _uiState.value = SearchUiState()
    }

    fun onSearch(query: String = _uiState.value.query) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) {
            onClearQuery()
            return
        }

        searchJob?.cancel()
        _uiState.update {
            it.copy(
                query = trimmed,
                searchState = ContentState.Loading,
            )
        }

        searchJob = viewModelScope.launch {
            executeSearch(trimmed)
        }
    }

    private suspend fun executeSearch(query: String) {
        repository.search(query)
            .onSuccess { paged ->
                _uiState.update {
                    it.copy(
                        submittedQuery = query,
                        searchResults = paged,
                        searchState = ContentState.Success,
                    )
                }
            }
            .onFailure { error ->
                if (error is CancellationException) throw error
                viewModelScope.coroutineContext.ensureActive()
                _uiState.update {
                    it.copy(
                        submittedQuery = query,
                        searchResults = null,
                        searchState = ContentState.Error(
                            error.message ?: "Unable to complete search"
                        ),
                    )
                }
            }
    }
}
