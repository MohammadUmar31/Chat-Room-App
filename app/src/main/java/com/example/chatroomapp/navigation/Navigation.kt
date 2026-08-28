package com.example.chatroomapp.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.chatroomapp.repository.AuthViewModel
import com.example.chatroomapp.screens.ChatRoomListScreen
import com.example.chatroomapp.screens.ChatScreenUI
import com.example.chatroomapp.screens.Screen
import com.example.chatroomapp.screens.SignInScreen
import com.example.chatroomapp.screens.SignUpScreen

import com.google.firebase.auth.FirebaseAuth

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Navigation(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    NavHost(
        navController = navController,
        startDestination = if(FirebaseAuth.getInstance().currentUser != null) Screen.ChatRoomsScreen.route else Screen.SignUpScreen.route
    ) {
        composable(Screen.SignUpScreen.route) {
            SignUpScreen(
                authViewModel = authViewModel,
                onNavigateToLogin = {
                    navController.navigate(Screen.LoginScreen.route)
                },
                onSignUpSuccess = {
                    navController.navigate(Screen.LoginScreen.route){
                        popUpTo(Screen.SignUpScreen.route){
                            inclusive=true
                        }
                    }
                }
            )
        }

        composable(Screen.LoginScreen.route) {
            SignInScreen(
                authViewModel = authViewModel,
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUpScreen.route)
                }
            ){
                navController.navigate(Screen.ChatRoomsScreen.route)
            }
        }
        composable (Screen.ChatRoomsScreen.route){
            ChatRoomListScreen(onJoinClick = { room ->
                navController.navigate("${Screen.ChatScreen.route}/${room.id}")
            })
        }
        composable("${Screen.ChatScreen.route}/{roomId}"){
            val roomId : String = it.arguments?.getString("roomId") ?: ""
            ChatScreenUI(roomId)
        }
    }
}