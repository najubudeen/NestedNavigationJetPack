package com.example.nestednavigationjetpack.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.nestednavigationjetpack.screens.ForgetPassScreen
import com.example.nestednavigationjetpack.screens.HomeScreen
import com.example.nestednavigationjetpack.screens.LoginScreen
import com.example.nestednavigationjetpack.screens.RegisterScreen
import com.example.nestednavigationjetpack.screens.ScreenA
import com.example.nestednavigationjetpack.screens.ScreenB

@Composable
fun Nav() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = Screens.AuthRoute.route){

        navigation(startDestination =Screens.ScreenLoginRoute.route ,route=Screens.AuthRoute.route){

            composable(route = Screens.ScreenLoginRoute.route){
                LoginScreen(navController = navController)
            }
            composable(route = Screens.ScreenRegisterRoute.route){
                RegisterScreen(navController = navController)
            }
            composable(route = Screens.ScreenForgetPassRoute.route){
                ForgetPassScreen(navController = navController)
            }

        }

        ///////////////////////////////////////////////////////

        navigation(startDestination = Screens.ScreenHomeRoute.route, route = Screens.AppRoute.route){

            composable(route = Screens.ScreenHomeRoute.route){
                HomeScreen(navController = navController)
            }
            composable(route = Screens.ScreenARoute.route){
                ScreenA(navController = navController)
            }
            composable(route = Screens.ScreenBRoute.route){
                ScreenB(navController = navController)
            }

        }
    }
}