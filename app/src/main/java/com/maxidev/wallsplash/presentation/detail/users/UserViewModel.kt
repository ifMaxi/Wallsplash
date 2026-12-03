package com.maxidev.wallsplash.presentation.detail.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.maxidev.wallsplash.domain.repository.UserRepository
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

@HiltViewModel(assistedFactory = UserViewModel.Factory::class)
class UserViewModel @AssistedInject constructor(
    private val repository: UserRepository,
    @Assisted private val navKey: String
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(navKey: String): UserViewModel
    }

    private val _uiState = MutableStateFlow(UserUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadResources()
    }

    private fun loadResources() {
        viewModelScope.launch {
            try {
                val userDeferred = repository.fetchUser(navKey)
                val userPhotosDeferred = repository.fetchUserPhotos(id = navKey)
                    .cachedIn(viewModelScope)
                val userCollectionsDeferred = repository.fetchUserCollections(id = navKey)
                    .cachedIn(viewModelScope)

                _uiState.update { state ->
                    state.copy(
                        user = userDeferred,
                        userPhotos = userPhotosDeferred,
                        userCollections = userCollectionsDeferred,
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
        loadResources()
    }
}