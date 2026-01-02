package com.example.mylistsapp

import ShoppingDatabase
import ShoppingListScreen
import ShoppingListTheme
import ShoppingListViewModel
import ShoppingRepository
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.room.Room
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = Room.databaseBuilder(
            applicationContext,
            ShoppingDatabase::class.java,
            "shopping_id"
        ).build()

        val repository = ShoppingRepository(database.ShoppingDao())
        val viewModel = ShoppingListViewModel(repository)

        setContent {
            ShoppingListTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ShoppingListScreen(viewModel = viewModel)
                }
            }
        }
    }
}


