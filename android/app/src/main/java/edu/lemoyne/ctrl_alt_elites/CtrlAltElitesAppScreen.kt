package edu.lemoyne.ctrl_alt_elites

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun CtrlAltElitesAppScreen(
    modifier: Modifier = Modifier,
    showcaseState: ShowcaseUiState = ShowcaseUiState.Loading,
    onRefreshShowcase: () -> Unit = {},
) {
    var selectedItemId by rememberSaveable { mutableStateOf<Int?>(null) }

    val selectedDestination = (showcaseState as? ShowcaseUiState.Success)?.items?.find { it.id == selectedItemId }

    if (selectedDestination != null) {
        DestinationDetailsScreen(
            item = selectedDestination,
            onBack = { selectedItemId = null },
            modifier = modifier,
        )
    } else {
        DestinationsListScreen(
            showcaseState = showcaseState,
            onRefreshShowcase = onRefreshShowcase,
            onSelectItem = { item -> selectedItemId = item.id },
            modifier = modifier,
        )
    }
}

@Composable
fun DestinationsListScreen(
    showcaseState: ShowcaseUiState,
    onRefreshShowcase: () -> Unit,
    onSelectItem: (ShowcaseItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
    ) {
        Text(
            text = "Travel Bucket List",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Explore Destinations",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            when (showcaseState) {
                is ShowcaseUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is ShowcaseUiState.Success -> {
                    if (showcaseState.items.isEmpty()) {
                        Text(
                            text = "No destinations found.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize(),
                        ) {
                            items(showcaseState.items) { item ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onSelectItem(item) },
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                                    ) {
                                        if (!item.imageUrl.isNullOrBlank()) {
                                            AsyncImage(
                                                model = item.imageUrl,
                                                contentDescription = item.name ?: "Destination Image",
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .size(70.dp)
                                                    .clip(RoundedCornerShape(8.dp)),
                                            )
                                        } else {
                                            Image(
                                                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                                                contentDescription = item.name ?: "Destination Image",
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .size(70.dp)
                                                    .clip(RoundedCornerShape(8.dp)),
                                            )
                                        }

                                        Column(
                                            modifier = Modifier.weight(1f),
                                        ) {
                                            Text(
                                                text = item.name ?: "Untitled Destination",
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                            )
                                            item.country?.let { country ->
                                                Text(
                                                    text = country,
                                                    fontSize = 13.sp,
                                                    color = MaterialTheme.colorScheme.primary,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                is ShowcaseUiState.Error -> {
                    Text(
                        text = showcaseState.message,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onRefreshShowcase,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Refresh Destinations")
        }
    }
}

@Composable
fun DestinationDetailsScreen(
    item: ShowcaseItem,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler { onBack() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
    ) {
        TextButton(onClick = onBack) {
            Text(text = "← Back to Destinations")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (!item.imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.name ?: "Destination Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(12.dp)),
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Text(
            text = item.name ?: "Untitled Destination",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
        )

        item.country?.let { country ->
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Country: $country",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "About this Destination",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = item.description ?: "No description provided.",
            fontSize = 15.sp,
            lineHeight = 22.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        item.bestTime?.let { bestTime ->
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Best Time to Visit",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = bestTime,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        item.attractions?.let { attractions ->
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Top Attractions",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = attractions,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
