package com.example.androidsdktask6.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidsdktask6.domain.GetCatsPhotosUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.plus

data class UiState(
    val photos: List<ImageItem> = emptyList(),
    val page: Int = 1,
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val selectedPhoto: ImageItem? = null,
)

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()
    private val useCase = GetCatsPhotosUseCase()

    init {
        viewModelScope.launch {
            try {
                getNewPhotos()
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, isError = true) }
                Log.d("MainViewModel", "${e.cause}")
            }
        }
    }

    fun selectImage(item: ImageItem) {
        _uiState.update { it.copy(selectedPhoto = item) }
    }

    fun loadNewPage() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, page = it.page + 1) }
            getNewPhotos()
        }
    }

    private suspend fun getNewPhotos() {
        val cats = useCase(uiState.value.page)
        _uiState.update { it.copy(photos = it.photos + cats, isLoading = false) }
    }
}
