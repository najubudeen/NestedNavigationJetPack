package com.example.nestednavigationjetpack.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.nestednavigationjetpack.navigation.Screens

@Composable
fun ForgetPassScreen(navController: NavController,modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Forget pass screen", fontSize = 40.sp)
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            navController.navigate(Screens.ScreenLoginRoute.route)
        }) {
            Text(text = "set Pass (Go Login)", fontSize = 25.sp)
        }
    }
}