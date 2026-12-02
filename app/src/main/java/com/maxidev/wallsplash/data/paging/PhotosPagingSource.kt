package com.maxidev.wallsplash.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.maxidev.wallsplash.data.mappers.asDomain
import com.maxidev.wallsplash.data.remote.WallsplashApiService
import com.maxidev.wallsplash.data.remote.dto.PhotosDto
import com.maxidev.wallsplash.domain.model.Photos
import com.maxidev.wallsplash.utils.Constants.PAGE_NUMBER
import okio.IOException
import retrofit2.HttpException

class PhotosPagingSource(
    private val apiService: WallsplashApiService
) : PagingSource<Int, Photos>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Photos> {
        return try {
            val page = params.key ?: PAGE_NUMBER
            val perPage = params.loadSize
            val response = apiService.getPhotos(page = page, perPage = perPage)
            val mappedResponse = response.map(PhotosDto::asDomain)
            val prevKey = if (page == 1) null else page - 1
            val nextKey = if (mappedResponse.isEmpty()) null else page + 1

            LoadResult.Page(
                data = mappedResponse,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (e: HttpException) {
            LoadResult.Error(e)
        } catch (e: IOException) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Photos>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}