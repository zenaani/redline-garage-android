package com.zenaani.redlinegarage.ui.search

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.zenaani.redlinegarage.core.components.RedlineSearchBar
import com.zenaani.redlinegarage.ui.theme.BodoniModa
import com.zenaani.redlinegarage.ui.theme.Inter

private val PopularSearches = listOf(
    "Honda",
    "Naked Sport",
    "Yamaha",
)

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SearchScreenContent(
        uiState = uiState,
        onQueryChange = viewModel::onQueryChange,
        onSearch = viewModel::onSearch,
        onClear = viewModel::onClearQuery,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SearchScreenContent(
    uiState: SearchUiState,
    onQueryChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    onClear: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "SEARCH",
            fontSize = 22.sp,
            color = Color.White,
            fontFamily = BodoniModa,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "BIKES, BRANDS & ACCESSORIES",
            fontSize = 9.sp,
            color = Color(0xFF949494),
            fontWeight = FontWeight.ExtraLight,
            letterSpacing = 2.sp,
        )

        Spacer(modifier = Modifier.height(18.dp))

        RedlineSearchBar(
            query = uiState.query,
            onQueryChange = onQueryChange,
            onSearch = onSearch,
            onClear = onClear,
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (uiState.query.isBlank()) {
            Text(
                text = "POPULAR SEARCHES",
                fontSize = 10.sp,
                color = Color(0xFF949494),
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
            )

            Spacer(modifier = Modifier.height(12.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                PopularSearches.forEach { suggestion ->
                    SearchSuggestionChip(
                        label = suggestion,
                        onClick = {
                            onQueryChange(suggestion)
                            onSearch(suggestion)
                        },
                    )
                }
            }
        } else {
            Text(
                text = "RESULTS FOR \"${uiState.query.trim().uppercase()}\"",
                fontSize = 10.sp,
                color = Color(0xFF949494),
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
            )
        }

        Spacer(modifier = Modifier.navigationBarsPadding())
        Spacer(modifier = Modifier.height(108.dp))
    }
}

@Composable
private fun SearchSuggestionChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape,
        color = Color(0xFF0A0A0A),
        border = BorderStroke(1.dp, Color(0xFF1A1A1A)),
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
        ) {
            Text(
                text = label,
                fontFamily = Inter,
                fontSize = 12.sp,
                color = Color(0xFFDADADC),
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0B0B0E)
@Composable
private fun SearchScreenPreview() {
    var state by remember { mutableStateOf(SearchUiState()) }
    SearchScreenContent(
        uiState = state,
        onQueryChange = { state = state.copy(query = it) },
        onSearch = { state = state.copy(submittedQuery = it) },
        onClear = { state = SearchUiState() },
    )
}
