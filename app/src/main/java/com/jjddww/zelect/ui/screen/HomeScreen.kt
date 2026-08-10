package com.jjddww.zelect.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jjddww.zelect.network.component.HomeComponent
import com.jjddww.zelect.viewmodel.uistate.HomeUiState

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        when (uiState) {
            HomeUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                )
            }

            is HomeUiState.Success -> {
                HomeContent(
                    components = uiState.components,
                )
            }

            is HomeUiState.Error -> {
                ErrorContent(
                    message = uiState.message,
                    onRetry = onRetry,
                    modifier = Modifier.align(Alignment.Center),
                )
            }
        }
    }
}

@Composable
private fun HomeContent(
    components: List<HomeComponent>,
    modifier: Modifier = Modifier,
) {
    if (components.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text("표시할 홈 데이터가 없습니다.")
        }

        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        items(
            items = components,
            key = { component -> component.id },
        ) { component ->
            when (component) {
                is HomeComponent.Exhibition -> {
                    ExhibitionComponent(component)
                }

                is HomeComponent.ProductList -> {
                    ProductListComponent(component)
                }
            }

            HorizontalDivider()
        }
    }
}

@Composable
private fun ExhibitionComponent(
    component: HomeComponent.Exhibition,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = component.title,
            style = MaterialTheme.typography.titleLarge,
        )

        component.items.forEach { item ->
            Text(
                text = "전시: ${item.title}",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Composable
private fun ProductListComponent(
    component: HomeComponent.ProductList,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "${component.title} (${component.variant})",
            style = MaterialTheme.typography.titleLarge,
        )

        component.products.forEach { product ->
            Text(
                text = "${product.name} / ${product.price}원",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error,
        )

        Button(
            onClick = onRetry,
        ) {
            Text("다시 시도")
        }
    }
}