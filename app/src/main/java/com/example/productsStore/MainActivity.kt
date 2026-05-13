package com.example.productsStore

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.productsStore.core.ui.theme.ProductStoreTheme
import com.example.productsStore.feature.main.MainScreen
import com.example.productsStore.navigation.NavigationRoot

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductStoreTheme() {
                NavigationRoot()
            }
        }
    }
}
