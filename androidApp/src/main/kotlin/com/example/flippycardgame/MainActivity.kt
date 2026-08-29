package com.example.flippycardgame

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.flippycardgame.data.AppContainer
import com.example.flippycardgame.data.AppContextProvider
import com.example.flippycardgame.navigation.App
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class FlippyCardGameApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppContextProvider.context = applicationContext

        CoroutineScope(Dispatchers.IO).launch {
            AppContainer.deckRepository.seedIfEmpty()
        }
    }
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}