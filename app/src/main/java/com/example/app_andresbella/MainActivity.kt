package com.example.app_andresbella

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app_andresbella.ui.screens.ProductosScreen
import com.example.app_andresbella.ui.theme.App_AndresbellaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App_AndresbellaTheme {
                val vm: com.example.app_andresbella.presentation.viewmodel.MainViewModel = viewModel()
                ProductosScreen(vm)
            }
        }
    }
}


