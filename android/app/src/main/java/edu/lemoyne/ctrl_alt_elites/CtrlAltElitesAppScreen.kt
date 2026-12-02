package edu.lemoyne.ctrl_alt_elites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CtrlAltElitesAppScreen(
    modifier: Modifier = Modifier,
    showcaseState: ShowcaseUiState = ShowcaseUiState.Loading,
    onRefreshShowcase: () -> Unit = {},
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        when (showcaseState) {
            is ShowcaseUiState.Loading -> {
                CircularProgressIndicator()
            }

            is ShowcaseUiState.Success -> {
                if (showcaseState.items.isEmpty()) {
                    Text(text = "No items available.")
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        items(showcaseState.items) { item ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = item.title ?: "Untitled",
                                        style = MaterialTheme.typography.titleMedium,
                                    )
                                    item.description?.let {
                                        Text(
                                            text = it,
                                            style = MaterialTheme.typography.bodyMedium,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            is ShowcaseUiState.Error -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = showcaseState.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = onRefreshShowcase, modifier = Modifier.padding(top = 8.dp)) {
                        Text(text = "Retry")
                    }
                }
            }
        }
    }
}
