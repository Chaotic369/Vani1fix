package com.vani.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vani.app.VaniApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        handleIntent(intent)
        setContent { VaniTheme { Root() } }
    }
    override fun onNewIntent(intent: Intent) { super.onNewIntent(intent); handleIntent(intent) }
    private fun handleIntent(i: Intent?) { i?.getStringExtra("listen")?.let { src -> window.decorView.post { VaniApp.get(this).controller.startListening(src) } } }
}

private enum class Tab(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Home("Home", Icons.Outlined.Home), Actions("Actions", Icons.Outlined.GridView), Chat("AI Chat", Icons.Outlined.AutoAwesome), Settings("Settings", Icons.Outlined.Tune)
}

@Composable private fun Root() {
    var tab by rememberSaveable { mutableStateOf(Tab.Home) }
    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        WaveGrid(AccentBright)
        Column(Modifier.fillMaxSize().systemBarsPadding()) {
            Box(Modifier.weight(1f).fillMaxWidth()) {
                when (tab) { Tab.Home -> HomeScreen(); Tab.Actions -> ActionsScreen(); Tab.Chat -> ChatScreen(); Tab.Settings -> SettingsScreen() }
            }
            Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).height(64.dp)) {
                Tab.entries.forEach { t ->
                    Column(Modifier.weight(1f).fillMaxHeight().clickable { tab = t }, verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(t.icon, t.label, tint = if (tab == t) AccentBright else MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(22.dp))
                        Text(t.label, fontSize = 11.sp, color = if (tab == t) AccentBright else MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                    }
                }
            }
        }
    }
}
