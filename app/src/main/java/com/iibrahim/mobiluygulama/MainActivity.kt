package com.iibrahim.mobiluygulama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iibrahim.mobiluygulama.ui.theme.MobilAndroidUygulamaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MobilAndroidUygulamaTheme {
                AppScreen()
            }
        }
    }
}

@Composable
private fun AppScreen() {
    val tikCount = remember { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Merhaba Android!",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Sayaç: ${tikCount.value}",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 12.dp, bottom = 20.dp)
            )
            Button(onClick = { tikCount.value += 1 }) {
                Text("Tıkla")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppScreenPreview() {
    MobilAndroidUygulamaTheme {
        AppScreen()
    }
}
