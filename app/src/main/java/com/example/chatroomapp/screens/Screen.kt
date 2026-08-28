package com.example.chatroomapp.screens

sealed class Screen(val route : String) {
    object LoginScreen: Screen("Loginscreen")
    object SignUpScreen: Screen("Signupscreen")
    object ChatRoomsScreen: Screen("chatroomscreen")
    object ChatScreen: Screen("chatscreen")
}

