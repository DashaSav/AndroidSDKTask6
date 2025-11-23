package com.example.androidsdktask6.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.integration.compose.placeholder
import com.example.androidsdktask6.R
import kotlinx.coroutines.flow.filterNotNull

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun MainScreen(viewModel: MainViewModel, navController: NavHostController) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val spanCount = integerResource(R.integer.span_count)
    val gridState = rememberLazyGridState()

    LaunchedEffect(gridState) {
        snapshotFlow {
            gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
        }
            .filterNotNull()
            .collect { lastVisibleItemIndex ->
                if (lastVisibleItemIndex >= gridState.layoutInfo.totalItemsCount - 5) {
                    viewModel.loadNewPage()
                }
            }
    }

    if (uiState.isLoading) {
        Box(Modifier.fillMaxSize()) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(50.dp),
                strokeWidth = 8.dp,
            )
        }
    }

    LazyVerticalGrid(
        state = gridState,
        columns = GridCells.Fixed(spanCount),
        contentPadding = PaddingValues(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(uiState.photos) {
            GlideImage(
                model = it.previewUrl,
                modifier = Modifier
                    .size(100.dp)
                    .clickable {
                        viewModel.selectImage(it)
                        navController.navigate(route = "Detail")
                    },
                contentDescription = null,
                loading = placeholder {
                    Image(
                        painter = painterResource(R.drawable.downloading_24dp),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(Color.Green),
                        modifier = Modifier.fillMaxSize()
                    )
                },
                failure = placeholder {
                    Image(
                        painter = painterResource(R.drawable.error_24dp),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(Color.Red),
                        modifier = Modifier.fillMaxSize()
                    )
                },
            )
        }
    }
}