package com.onstream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OnStreamTheme {
                // A top-level scaffold composition
                OnStreamScaffold(
                    onDrawerToggle = { }
                )
            }
        }
    }
}

@Composable
fun OnStreamTheme(content: @Composer.() -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme(
            primary = MaterialColor.Blue700,
            secondary = MaterialColor.Green600,
            background = Color(0xFF050505),
            surface = Color(0xFF121212),
            error = MaterialColor.Red600,
            onPrimary = Color(0xFFFFFFFF),
            onSecondary = Color(0xFFFFFFFF),
            onBackground = Color(0xFFFFFFFF),
            onError = Color(0xFFFFFFFF)
        ),
        content = content
    )
}

@Composable
fun OnStreamScaffold(
    onDrawerToggle: () -> Unit,
    content: @Composer.() -> Unit
) {
    Scaffold(
        topBar = {
            OnStreamTopAppBar()
        },
        drawer = {
            OnStreamDrawer()
        }
    ) {
        BoxWithConstraints {
            content()
        }
    }
}

@Composable
fun OnStreamTopAppBar() {
    TopAppBar(
        title = {
            Text(
                text = "OnStream TV",
                style = MaterialTheme.typography.h6,
                color = MaterialTheme.colorScheme.onPrimary
            )
        },
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Open navigation drawer",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
fun OnStreamDrawer() {
    Drawer(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "OnStream TV",
                style = MaterialTheme.typography.h6,
                modifier = Modifier.padding(16.dp, 16.dp, 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Navigation items
            navigationItem(
                "Home",
                icon = Icons.Home,
                onClick = { /* Handle home selection */ }
            )
            navigationItem(
                "Movies",
                icon = Icons.Category,
                onClick = { /* Handle movies selection */ }
            )
            navigationItem(
                "Shows",
                icon = Icons.Movie,
                onClick = { /* Handles shows selection */ }
            )
            navigationItem(
                "My List",
                icon = Icons.Outline,
                onClick = { /* Handles my list selection */ }
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Version 1.1.0",
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun navigationItem(
    text: String,
    icon: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        colors = ButtonColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = text, style = MaterialTheme.typography.body1)
        }
    }
}

@Composable
fun ChannelGrid(channels: List<Channel>, onChannelSelected: (Channel) -> Unit) {
    LazyColumn(
        contentPadding = PaddingStart(16.dp), verticalArrangement = Arrangement.spacedBy(8)
    ) {
        items(channels) { channel ->
            OnStreamChannelCard(
                channel = channel,
                onSelect = { onChannelSelected(channel) }
            )
        }
    }
}

data class Channel(
    val id: String,
    val name: String,
    val logoUrl: String,
    val status: String
)

@Composable
fun OnStreamChannelCard(
    channel: Channel,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = CardElevation.Level2,
        colors = CardColors(
            backgroundColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Modifier.clickable(onClick = onSelect) {
            // Ripple effect handled automatically
        }
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),
                contentDescription = channel.name,
                color = MaterialTheme.colorScheme.secondary,
            ) {
                // Logo placeholder - in real app, use Coil to load from channel.logoUrl
                Icon(
                    Icons.Default.Media,
                    contentDescription = channel.name,
                    tint = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = channel.name,
                style = MaterialTheme.typography.body1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
            Text(
                text = channel.status,
                style = MaterialTheme.typography.caption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun OnStreamVideoPlayer(videoUrl: String) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text(
            text = "Playing OnStream TV Stream",
            style = MaterialTheme.typography.h5,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedButton(
            onClick = { /* Handle play */ },
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Text("Play Live TV")
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(
            onClick = { /* Handle cast */ },
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Text("Cast to Device")
        }
    }
}

@Composable
fun OnStreamSearchBar(onSearch: (String) -> Unit) {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        label = { Text("Search") },
        placeholder = { Text("Search channels, shows, movies") },
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        singleLine = true,
        keyboardOptions = androidx.compose.ui.input.keyboard.keyboardOptions(
            keyboardType = androidx.compose.ui.input.keyboard.KeyboardType.URL
        ),
        onSubmit = onSearch
    )
}