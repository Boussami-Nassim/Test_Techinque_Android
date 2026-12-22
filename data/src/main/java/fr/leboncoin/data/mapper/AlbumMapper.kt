package fr.leboncoin.data.mapper

import fr.leboncoin.data.local.entity.AlbumEntity
import fr.leboncoin.data.local.entity.AlbumWithFavorite
import fr.leboncoin.data.remote.model.AlbumDto
import fr.leboncoin.domain.model.Album

fun AlbumDto.toEntity(): AlbumEntity = AlbumEntity(
    id = id,
    albumId = albumId,
    title = title,
    url = url,
    thumbnailUrl = thumbnailUrl,
)

fun AlbumWithFavorite.toDomain(): Album = Album(
    id = album.id,
    albumId = album.albumId,
    title = album.title,
    url = album.url,
    thumbnailUrl = album.thumbnailUrl,
    isFavorite = isFavorite,
)
