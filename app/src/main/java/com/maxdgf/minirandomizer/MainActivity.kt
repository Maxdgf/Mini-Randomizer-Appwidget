package com.maxdgf.minirandomizer


import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.maxdgf.minirandomizer.ui.theme.MiniRandomizerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // app's version name
        val versionName = this.packageManager
            .getPackageInfo(this.packageName, 0)
            .versionName

        setContent {
            MiniRandomizerTheme {
                DefaultScreen(versionName = versionName)
            }
        }
    }
}

/** Creates app's default start screen.
 * @param versionName app's version name */
@Composable
private fun DefaultScreen(versionName: String?) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
        ) {
            ElevatedCard(modifier = Modifier.align(alignment = Alignment.Center)) {
                // Text guide, how to pin widget
                val appName = stringResource(R.string.app_name)
                Text(
                    modifier = Modifier.padding(all = 10.dp),
                    text = """
                       To pin $appName's appwidget:
                            
                    1) Long-press on the home screen, 
                    2) Tap the "Widgets" button, 
                    3) Then find and add the widget.
                    4) Done!
                """.trimIndent()
                )
            }

            versionName?.let { name ->
                // App version view
                Text(
                    modifier = Modifier
                        .align(alignment = Alignment.BottomCenter)
                        .padding(bottom = 10.dp),
                    text = "version: $name",
                    fontWeight = FontWeight.Light
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DefaultScreenPreview() {
    DefaultScreen(versionName = "1.1")
}