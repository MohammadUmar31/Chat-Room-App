package com.example.chatroomapp.repository

import com.example.chatroomapp.database.Result
import com.google.firebase.firestore.FirebaseFirestore
import com.example.chatroomapp.database.Room
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class RoomRepository(private val firestore: FirebaseFirestore){
    suspend fun createRoom(name : String): Result<Unit> = try {
        val room = Room(name=name)
        firestore.collection("rooms").add(room).await()
        Result.Success(Unit)
    }
    catch (e : Exception){
        Result.Error(e)
    }

    fun getRoomsRealtime(): Flow<List<Room>> = callbackFlow {
        val subscription = firestore.collection("rooms")
            .addSnapshotListener { querySnapshot, _ ->
                querySnapshot?.let {
                    trySend(it.documents.map { document ->
                        document.toObject(Room::class.java)!!.copy(id = document.id)
                    }).isSuccess
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun getRooms() : Result<List<Room>> = try {
        val querySnapshot = firestore.collection("rooms").get().await()
        val rooms = querySnapshot.documents.map{document->
            document.toObject(Room::class.java)!!.copy(id = document.id)
        }
        Result.Success(rooms)
    }
    catch (e: Exception){
        Result.Error(e)
    }
 }