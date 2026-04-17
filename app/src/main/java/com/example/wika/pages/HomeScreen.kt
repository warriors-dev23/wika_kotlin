package com.example.wika.pages

import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Text("Home Screen", color = Color.White, modifier = Modifier.clickable(
        onClick = { navController.popBackStack() }
    ))
}