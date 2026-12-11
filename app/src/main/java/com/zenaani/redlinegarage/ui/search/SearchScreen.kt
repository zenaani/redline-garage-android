package com.zenaani.redlinegarage.ui.search

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.zenaani.redlinegarage.core.components.BikeCard
import com.zenaani.redlinegarage.core.components.RedlineSearchBar
import com.zenaani.redlinegarage.data.dto.BikeSearchDto
import com.zenaani.redlinegarage.data.dto.BikeSearchPagedDto
import com.zenaani.redlinegarage.ui.home.ContentState
import com.zenaani.redlinegarage.ui.theme.BodoniModa
import com.zenaani.redlinegarage.ui.theme.Inter

private val PopularSearches = listOf(
    "Versys",
    "Yamaha",
    "Super Duke",
)

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = hiltViewModel(),
    onItemClick: (Int) -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SearchScreenContent(
        uiState = uiState,
        onQueryChange = viewModel::onQueryChange,
        onSearch = viewModel::onSearch,
        onClear = viewModel::onClearQuery,
        onItemClick = onItemClick,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SearchScreenContent(
    uiState: SearchUiState,
    onQueryChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    onClear: () -> Unit,
    onItemClick: (Int) -> Unit,
) {
    val navBarBottomPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .padding(horizontal = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "SEARCH",
            fontSize = 28.sp,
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

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            when {
                uiState.query.isBlank() -> {
                    Column {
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
                                SearchPillChip(
                                    label = suggestion,
                                    onClick = { onSearch(suggestion) },
                                )
                            }
                        }
                    }
                }

                uiState.searchState is ContentState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 36.dp),
                    )
                }

                uiState.searchState is ContentState.Error -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = uiState.searchState.message,
                            fontFamily = Inter,
                            fontSize = 13.sp,
                            color = Color(0xFF949494),
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        SearchPillChip(
                            label = "Retry",
                            onClick = { onSearch(uiState.query) },
                        )
                    }
                }

                uiState.searchState is ContentState.Success -> {
                    val results = uiState.searchResults?.content.orEmpty()
                    if (results.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 24.dp),
                        ) {
                            Text(
                                text = "NO MATCHES FOUND",
                                fontSize = 10.sp,
                                color = Color(0xFF949494),
                                fontWeight = FontWeight.Medium,
                                letterSpacing = 2.sp,
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Try searching another model, variant, or segment.",
                                fontFamily = Inter,
                                fontSize = 13.sp,
                                color = Color(0xFF707078),
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 108.dp + navBarBottomPadding),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            item {
                                Text(
                                    text = "${results.size} RESULTS FOR \"${(uiState.submittedQuery ?: uiState.query).trim().uppercase()}\"",
                                    fontSize = 10.sp,
                                    color = Color(0xFF949494),
                                    fontWeight = FontWeight.Medium,
                                    letterSpacing = 2.sp,
                                    modifier = Modifier.padding(bottom = 4.dp),
                                )
                            }
                            items(results, key = { it.id }) { bike ->
                                BikeCard(
                                    brand = bike.brandName.orEmpty(),
                                    model = bike.modelName,
                                    segment = bike.segment.orEmpty(),
                                    variant = bike.variant.orEmpty(),
                                    engineCc = bike.engineCc,
                                    imageUrl = bike.imageUrl,
                                    onClick = { onItemClick(bike.id) },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchPillChip(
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
    var state by remember {
        mutableStateOf(
            SearchUiState(
                query = "CB300R",
                submittedQuery = "CB300R",
                searchResults = BikeSearchPagedDto(
                    content = listOf(
                        BikeSearchDto(
                            id = 1,
                            brandId = 1,
                            brandName = "Honda",
                            modelName = "CB300R",
                            variant = "Standard",
                            segment = "Naked Sport",
                            engineCc = 286.0,
                        ),
                    ),
                    last = true,
                    page = 0,
                    pageSize = 20,
                    totalElements = 1,
                    totalPages = 1,
                ),
                searchState = ContentState.Success,
            )
        )
    }
    SearchScreenContent(
        uiState = state,
        onQueryChange = { state = state.copy(query = it) },
        onSearch = { state = state.copy(submittedQuery = it) },
        onClear = { state = SearchUiState() },
        onItemClick = {},
    )
}
