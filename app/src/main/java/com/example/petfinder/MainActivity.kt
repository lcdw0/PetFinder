package com.example.petfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.petfinder.ui.navigation.AppNavigation
import com.example.petfinder.ui.theme.PetFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PetFinderTheme {
                AppNavigation()
            }
        }
    }
}