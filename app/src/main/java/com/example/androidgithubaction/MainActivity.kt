package com.example.androidgithubaction

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidGitHubActionTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
private fun AndroidGitHubActionTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF315C45),
            onPrimary = Color.White,
            secondary = Color(0xFF52685A),
            background = Color(0xFFF5F7F2),
            surface = Color(0xFFFFFEFA),
            onSurface = Color(0xFF1A1C19),
        ),
        content = content,
    )
}

@Composable
private fun HomeScreen() {
    var dialog by remember { mutableStateOf<InformationDialog?>(null) }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .padding(horizontal = 24.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp, vertical = 36.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Surface(
                        modifier = Modifier.size(64.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                    ) {
                        androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "GH",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                    Text(
                        text = "Android GitHub Action",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Aplikasi Android native dengan Kotlin dan Jetpack Compose",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(32.dp))
                    Button(
                        onClick = {
                            dialog = InformationDialog(
                                title = "Informasi Aplikasi",
                                message = "Versi aplikasi: ${BuildConfig.VERSION_NAME}",
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Informasi Aplikasi")
                    }
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            dialog = InformationDialog(
                                title = "Informasi Perangkat",
                                message = deviceInformation(),
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Informasi Perangkat")
                    }
                }
            }
        }
    }

    dialog?.let { information ->
        AlertDialog(
            onDismissRequest = { dialog = null },
            title = { Text(information.title) },
            text = { Text(information.message) },
            confirmButton = {
                TextButton(onClick = { dialog = null }) {
                    Text("Tutup")
                }
            },
            shape = RoundedCornerShape(24.dp),
        )
    }
}

private data class InformationDialog(
    val title: String,
    val message: String,
)

private fun deviceInformation(): String = buildString {
    appendLine("Nama perangkat: ${Build.DEVICE}")
    appendLine("Model: ${Build.MODEL}")
    appendLine("Versi Android: ${Build.VERSION.RELEASE}")
    append("SDK: ${Build.VERSION.SDK_INT}")
}
