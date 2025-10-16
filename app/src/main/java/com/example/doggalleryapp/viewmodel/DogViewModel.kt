package com.example.doggalleryapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doggalleryapp.network.DogApi
import kotlinx.coroutines.launch
import java.io.IOException


sealed interface DogUiState {
    data class Success(val photos: List<String>) : DogUiState
    object Error : DogUiState
    object Loading : DogUiState
}


class DogViewModel : ViewModel() {
    var dogUiState: DogUiState by mutableStateOf(DogUiState.Loading)
        private set

    init {
        getDogPhotos()
    }

    private fun getDogPhotos() {
        viewModelScope.launch {
            dogUiState = try {
                val result = DogApi.retrofitService.getPhotos()
                DogUiState.Success(result.message)
            } catch (e: IOException) {
                DogUiState.Error
            }
        }
    }
}