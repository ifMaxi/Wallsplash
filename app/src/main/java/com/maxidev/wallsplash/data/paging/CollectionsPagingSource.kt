package com.maxidev.wallsplash.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.maxidev.wallsplash.data.mappers.asDomain
import com.maxidev.wallsplash.data.remote.WallsplashApiService
import com.maxidev.wallsplash.data.remote.dto.CollectionsDto
import com.maxidev.wallsplash.domain.model.Collections
import com.maxidev.wallsplash.utils.Constants.PAGE_NUMBER
import okio.IOException
import retrofit2.HttpException

class CollectionsPagingSource(
    private val apiService: WallsplashApiService
) : PagingSource<Int, Collections>() {

    override fun getRefreshKey(state: PagingState<Int, Collections>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Collections> {
        return try {
            val page = params.key ?: PAGE_NUMBER
            val perPage = params.loadSize
            val response = apiService.getCollections(page = page, perPage = perPage)
            val mappedResponse = response.map(CollectionsDto::asDomain)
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
}