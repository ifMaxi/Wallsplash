package com.maxidev.wallsplash.presentation.detail.photo

import com.maxidev.wallsplash.domain.model.PhotoDetail

data class PhotoDetailUiScreen(
    val detail: PhotoDetail? = null,
    val isLoading: Boolean = true,
    val isError: String? = null
)