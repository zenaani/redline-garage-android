package com.zenaani.redlinegarage.core.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zenaani.redlinegarage.ui.theme.Inter

private val SearchBarHeight = 54.dp
private val SearchBarBackground = Color(0xFF0A0A0A)
private val SearchBarIdleBorder = Color(0xFF1A1A1A)
private val SearchBarFocusedBorder = Color(0xFF3A3A42)
private val SearchBarCursorColor = Color(0xFFCC0000)
private val SearchBarPlaceholderColor = Color(0xFF707078)
private val SearchBarIconIdle = Color(0xFF949494)
private val SearchBarClearBg = Color(0xFF1A1A1A)

@Composable
fun RedlineSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search bikes, brands, specs...",
    focusRequester: FocusRequester = remember { FocusRequester() },
    onSearch: (String) -> Unit = {},
    onClear: () -> Unit = { onQueryChange("") },
) {
    var isFocused by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    val borderColor by animateColorAsState(
        targetValue = if (isFocused) SearchBarFocusedBorder else SearchBarIdleBorder,
        animationSpec = tween(durationMillis = 220),
        label = "searchBarBorder",
    )

    val leadingIconTint by animateColorAsState(
        targetValue = if (isFocused || query.isNotEmpty()) Color.White else SearchBarIconIdle,
        animationSpec = tween(durationMillis = 220),
        label = "searchIconTint",
    )

    BasicTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier
            .fillMaxWidth()
            .height(SearchBarHeight)
            .focusRequester(focusRequester)
            .onFocusChanged { isFocused = it.isFocused },
        singleLine = true,
        textStyle = TextStyle(
            color = Color.White,
            fontFamily = Inter,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
        ),
        cursorBrush = SolidColor(SearchBarCursorColor),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(
            onSearch = {
                keyboardController?.hide()
                focusManager.clearFocus()
                onSearch(query)
            }
        ),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(SearchBarHeight)
                    .clip(CircleShape)
                    .background(SearchBarBackground, CircleShape)
                    .border(width = 1.5.dp, color = borderColor, shape = CircleShape)
                    .padding(start = 18.dp, end = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    modifier = Modifier.size(20.dp),
                    tint = leadingIconTint,
                )

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (query.isEmpty()) {
                        Text(
                            text = placeholder,
                            color = SearchBarPlaceholderColor,
                            fontFamily = Inter,
                            fontSize = 14.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    innerTextField()
                }

                AnimatedVisibility(
                    visible = query.isNotEmpty(),
                    enter = fadeIn(tween(150)) + scaleIn(tween(150), initialScale = 0.8f),
                    exit = fadeOut(tween(150)) + scaleOut(tween(150), targetScale = 0.8f),
                ) {
                    Box(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(SearchBarClearBg, CircleShape)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onClear,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Clear search",
                            modifier = Modifier.size(15.dp),
                            tint = Color.White,
                        )
                    }
                }
            }
        },
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF0B0B0E)
@Composable
private fun RedlineSearchBarPreview() {
    var emptyQuery by remember { mutableStateOf("") }
    var filledQuery by remember { mutableStateOf("Honda CB300R") }

    Column(
        modifier = Modifier
            .background(Color(0xFF0B0B0E))
            .padding(16.dp),
    ) {
        RedlineSearchBar(
            query = emptyQuery,
            onQueryChange = { emptyQuery = it },
        )
        Spacer(modifier = Modifier.height(12.dp))
        RedlineSearchBar(
            query = filledQuery,
            onQueryChange = { filledQuery = it },
        )
    }
}
