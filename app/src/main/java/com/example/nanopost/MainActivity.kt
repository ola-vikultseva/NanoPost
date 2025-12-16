package com.example.nanopost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nanopost.core.ui.theme.NanoPostTheme
import com.example.nanopost.systemui.AppSystemBars
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NanoPostTheme {
                AppSystemBars()
                AppNavGraph()
            }
        }
    }
}