package com.example.chatroomapp.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatroomapp.database.Result
import com.example.chatroomapp.database.Room
import kotlinx.coroutines.launch

class RoomViewModel: ViewModel() {
    private val _rooms= MutableLiveData<List<Room>>()
    val rooms : LiveData<List<Room>> get() = _rooms
    private val roomRepository : RoomRepository
    init {
        roomRepository = RoomRepository(Injection.instance())
        loadRoomsRealtime()
    }
    fun createRoom(name : String){
        viewModelScope.launch {
            roomRepository.createRoom(name)
        }
    }

    private fun loadRoomsRealtime() {
        viewModelScope.launch {
            roomRepository.getRoomsRealtime().collect {
                _rooms.value = it
            }
        }
    }

    fun loadRooms(){
        viewModelScope.launch {
            when(val result = roomRepository.getRooms()){
                is Result.Success -> _rooms.value=result.data
                is Result.Error -> {
                    // Log error or show to user
                }
            }
        }
    }
}