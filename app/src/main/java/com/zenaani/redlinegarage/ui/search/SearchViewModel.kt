package com.zenaani.redlinegarage.ui.search

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class SearchUiState(
    val query: String = "",
    val submittedQuery: String? = null,
)

@HiltViewModel
class SearchViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    fun onQueryChange(newQuery: String) {
        _uiState.update {
            it.copy(
                query = newQuery,
                submittedQuery = if (newQuery.isBlank()) null else it.submittedQuery,
            )
        }
    }

    fun onClearQuery() {
        _uiState.update { SearchUiState() }
    }

    fun onSearch(query: String = _uiState.value.query) {
        val trimmed = query.trim()
        _uiState.update {
            it.copy(
                query = trimmed,
                submittedQuery = trimmed.takeIf { text -> text.isNotEmpty() },
            )
        }
    }
}
