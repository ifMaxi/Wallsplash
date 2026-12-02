package com.maxidev.wallsplash.data.mappers

import com.maxidev.wallsplash.data.remote.dto.PhotosDto
import com.maxidev.wallsplash.domain.model.Photos

fun PhotosDto.asDomain() =
    this.let { data ->
        Photos(
            id = data.id.orEmpty(),
            width = data.width ?: 0,
            height = data.height ?: 0,
            blurHash = data.blurHash.orEmpty(),
            urlFull = data.urls?.full.orEmpty(),
            urlRegular = data.urls?.regular.orEmpty(),
            userId = data.user?.username.orEmpty(),
            name = data.user?.name.orEmpty(),
            profileImageLarge = data.user?.profileImage?.large.orEmpty()
        )
    }