package com.onstream

import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.onstream.ui.OnStreamHomeScreen

// Preview for Android Studio
@Composable
fun OnStreamAppPreview() {
    MaterialTheme {
        OnStreamHomeScreen(
            channels = listOf(
                Channel(id = "1", name = "SS Premier League", logoUrl = "", status = "Live"),
                Channel(id = "2", name = "SS Football", logoUrl = "", status = "Live"),
                Channel(id = "3", name = "Movies", logoUrl = "", status = "Preview"),
                Channel(id = "4", name = "Shows", logoUrl = "", status = "Scheduled")
            ),
            onChannelSelected = { channel ->
                println("Selected channel: ${channel.name}")
            },
            onSearch = { query ->
                println("Search: $query")
            }
        )
    }
}