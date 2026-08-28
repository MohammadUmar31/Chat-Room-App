# Chat Room App

A real-time Android chat application built using Kotlin and Jetpack Compose. 
Users can create accounts, join chat rooms, and exchange messages in real time.

## Features

- User registration and login
- Firebase Authentication
- Create and view chat rooms
- Real-time messaging
- User information stored in Firestore
- Message timestamps
- Different UI for sent and received messages
- MVVM architecture

## Technologies Used

- Kotlin
- Jetpack Compose
- Android SDK
- Navigation Compose
- MVVM
- ViewModel
- Kotlin Coroutines
- Firebase Authentication
- Cloud Firestore
- Git & GitHub
- Android Studio

## Architecture

The application follows the MVVM architecture:

UI → ViewModel → Repository → Firebase

## Firebase

Firebase Authentication is used for user registration and login.

Cloud Firestore is used to store:

- User information
- Chat rooms
- Messages

## Project Structure

```text
com.example.chatroomapp
│
├── database
│   ├── User
│   ├── Room
│   ├── Message
│   └── Result
│
├── repository
│   ├── UserRepository
│   ├── RoomRepository
│   ├── MessageRepository
│   ├── AuthViewModel
│   ├── RoomViewModel
│   └── MessageViewModel
│
├── screens
│   ├── SignUpScreen
│   ├── SignInScreen
│   ├── ChatScreen
│   └── ...
│
└── navigation
    └── Navigation
