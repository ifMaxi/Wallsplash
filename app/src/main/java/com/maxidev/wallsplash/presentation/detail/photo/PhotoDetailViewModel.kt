package com.maxidev.wallsplash.presentation.detail.photo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maxidev.wallsplash.data.repository.DetailRepositoryImpl
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

@HiltViewModel(assistedFactory = PhotoDetailViewModel.Factory::class)
class PhotoDetailViewModel @AssistedInject constructor(
    private val repository: DetailRepositoryImpl,
    @Assisted val navKey: String
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: String) : PhotoDetailViewModel
    }

    private val _uiState = MutableStateFlow(PhotoDetailUiScreen())
    val uiState = _uiState.asStateFlow()

    init {
        resourceLoading(navKey)
    }

    private fun resourceLoading(photoId: String) {
        viewModelScope.launch {
            try {
                _uiState.update { state ->
                    state.copy(
                        detail = repository.fetchPhotoDetails(photoId),
                        isLoading = false
                    )
                }
            } catch (e: HttpException) {
                _uiState.update { state ->
                    state.copy(isLoading = false, isError = e.message())
                }
            } catch (e: IOException) {
                _uiState.update { state ->
                    state.copy(isLoading = false, isError = e.message)
                }
            }
        }
    }

    fun retryIfNotLoaded() {
        resourceLoading(navKey)
    }
}