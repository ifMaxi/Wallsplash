package com.maxidev.wallsplash.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.maxidev.wallsplash.data.paging.PhotosPagingSource
import com.maxidev.wallsplash.data.remote.WallsplashApiService
import com.maxidev.wallsplash.domain.model.Photos
import com.maxidev.wallsplash.domain.repository.PhotosRepository
import com.maxidev.wallsplash.utils.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class PhotosRepositoryImpl @Inject constructor(
    private val apiService: WallsplashApiService
): PhotosRepository {

    override fun fetchPhotos(): Flow<PagingData<Photos>> {
        val factory = { PhotosPagingSource(apiService = apiService) }
        val pagingConfig = PagingConfig(
            pageSize = Constants.PER_PAGE,
            enablePlaceholders = true
        )

        return Pager(
            config = pagingConfig,
            pagingSourceFactory = factory
        ).flow
            .flowOn(Dispatchers.IO)
    }
}