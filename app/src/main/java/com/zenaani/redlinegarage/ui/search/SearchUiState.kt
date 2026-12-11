package com.zenaani.redlinegarage.ui.search

import com.zenaani.redlinegarage.data.dto.BikeSearchPagedDto
import com.zenaani.redlinegarage.ui.home.ContentState

data class SearchUiState(
    val query: String = "",
    val submittedQuery: String? = null,
    val searchResults: BikeSearchPagedDto? = null,
    val searchState: ContentState = ContentState.Idle
)