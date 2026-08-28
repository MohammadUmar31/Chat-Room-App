package com.example.chatroomapp.repository

import com.example.chatroomapp.database.Result
import com.example.chatroomapp.database.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepository(private val auth : FirebaseAuth, private val firestore: FirebaseFirestore) {
    suspend fun signUp(email : String,password : String, firstName : String, lastName : String): Result<Boolean> =
        try {
            auth.createUserWithEmailAndPassword(email,password).await()
            val user=User(firstName,lastName,email)
            saveUserToFireStore(user)
            Result.Success(true)
        }
        catch (e : Exception){
            Result.Error(e)
        }


    suspend fun saveUserToFireStore(user : User) {
        firestore.collection("users").document(user.email).set(user).await()
    }

    suspend fun signIn(email: String,password: String): Result<Boolean> =
        try {
            auth.signInWithEmailAndPassword(email,password).await()
            Result.Success(true)
        }
        catch (e: Exception){
            Result.Error(e)
        }

    suspend fun getCurrentUser(): Result<User> =
        try {
            val email = auth.currentUser?.email
                ?: throw Exception("No user is currently logged in")

            val snapshot = firestore
                .collection("users")
                .document(email)
                .get()
                .await()

            val user = snapshot.toObject(User::class.java)
                ?: throw Exception("User not found")

            Result.Success(user)

        } catch (e: Exception) {
            Result.Error(e)
        }
}