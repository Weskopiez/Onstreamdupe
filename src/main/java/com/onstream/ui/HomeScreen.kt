package com.onstream.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.onstream.MainActivity.Channel

@Composable
fun OnStreamHomeScreen(
    channels: List<Channel>,
    onChannelSelected: (Channel) -> Unit,
    onSearch: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Fill,
        horizontalAlignment = Alignment.Start
    ) {
        // Search bar
        OnStreamSearchBar(onSearch = onSearch)

        Spacer(modifier = Modifier.height(12.dp))

        // Channel grid
        Text(
            text = "Live TV",
            style = MaterialTheme.typography.h6,
            modifier = Modifier.padding(16.dp, 8.dp, 16.dp)
        )

        ChannelGrid(
            channels = channels,
            onChannelSelected = onChannelSelected
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Featured content row
        Text(
            text = "Featured",
            style = MaterialTheme.typography.h6,
            modifier = Modifier.padding(16.dp, 8.dp, 16.dp)
        )

        // Featured cards row
        SingleColumnLayout(
            contentPadding = PaddingStart(16.dp),
            verticalArrangement = Arrangement.spacedBy(12)
        ) {
            // In a real app, these would be movie/show cards
            OnStreamFeaturedCard(
                title = "Cinemeta Catalog",
                subtitle = "Stremio addon integration",
                onClick = {}
            )
            OnStreamFeaturedCard(
                title = "Torrentio Streams",
                subtitle = "Torrent-based content",
                onClick = {}
            )
            OnStreamFeaturedCard(
                title = "OpenSubtitles",
                subtitle = "Subtitle search",
                onClick = {}
            )
        }
    }
}

@Composable
fun OnStreamFeaturedCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = CardElevation.Level1,
        colors = CardColors(
            backgroundColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Modifier.clickable(onClick = onClick) {
            // Ripple
        }
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.subtitle1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(16.dp, 0.dp, 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun OnStreamMoviesShowsScreen(
    filter: String = "",
    onItemSelected: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Fill,
        horizontalAlignment = Alignment.Start
    ) {
        OnStreamSearchBar(onSearch = { filter -> /* Handle filter */ })

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = filter.isNotEmpty() ? "Results for: $filter" : "Movies",
            style = MaterialTheme.typography.h6,
            modifier = Modifier.padding(16.dp, 8.dp, 16.dp)
        )

        // Movie/Show grid
        LazyColumn(
            contentPadding = PaddingStart(16.dp),
            verticalArrangement = Arrangement.spacedBy(8)
        ) {
            items(8) { index ->
                OnStreamMediaCard(
                    title = "Movie ${index + 1}",
                    subtitle = "2024 • HD",
                    onSelect = { onItemSelected("movie_$index") }
                )
            }
        }
    }
}

data class MediaItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val posterUrl: String
)

@Composable
fun OnStreamMediaCard(
    title: String,
    subtitle: String,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = CardElevation.Level2,
        colors = CardColors(
            backgroundColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Modifier.clickable(onClick = onSelect)
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .aspectRatio(0.66f)
                    .clip(RectangleShape),
                contentDescription = title,
                color = MaterialTheme.colorScheme.secondary,
            ) {
                Icon(
                    Icons.Default.Image,
                    contentDescription = title,
                    tint = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.size(60.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.body1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.caption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(16.dp, 0.dp, 16.dp)
            )
        }
    }
}

@Composable
fun OnStreamAddonsScreen(
    onAddonSelected: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Fill,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Addons",
            style = MaterialTheme.typography.h5,
            modifier = Modifier.padding(16.dp, 8.dp, 16.dp)
        )

        LazyColumn(
            contentPadding = PaddingStart(16.dp),
            verticalArrangement = Arrangement.spacedBy(8)
        ) {
            // Common addons based on the original OnStream TV Rea clone
            addonItem(
                "Cinemeta",
                "Stremio catalog addon",
                onAddonSelected
            )
            addonItem(
                "Torrentio",
                "Torrent stream addon",
                onAddonSelected
            )
            addonItem(
                "OpenSubtitles",
                "External subtitle search",
                onAddonSelected
            )
            addonItem(
                "Real-Debrid",
                "Premium debrid service",
                onAddonSelected
            )
        }
    }
}

@Composable
fun addonItem(
    title: String,
    description: String,
    onSelected: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = CardElevation.Level1,
        colors = CardColors(
            backgroundColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Modifier.clickable(onClick = { onSelected(title) })
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Icon(
                Icons.Default.Settings,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(32.dp).padding(16.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.body1,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = description,
                style = MaterialTheme.typography.caption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(16.dp, 0.dp, 16.dp)
            )
        }
    }
}