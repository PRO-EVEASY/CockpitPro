package com.cockpitpro.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.cockpitpro.app.ui.navigation.CockpitNavGraph
import com.cockpitpro.app.ui.theme.CockpitProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = (application as CockpitProApplication).repository
        setContent {
            CockpitProTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CockpitNavGraph(repository = repository)
                }
            }
        }
    }
}
