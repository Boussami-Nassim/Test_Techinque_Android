package fr.leboncoin.androidrecruitmenttestapp.testutil

import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.repository.AlbumRepository
import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlin.time.Duration.Companion.milliseconds

class FakeAlbumRepository : AlbumRepository {

    val albums = MutableStateFlow<List<Album>>(emptyList())

    var refreshResult: DataResult<Unit> = DataResult.Success(Unit)

    var remoteAlbums: List<Album>? = null

    val favoriteChanges = mutableListOf<Pair<Int, Boolean>>()

    override fun observeAlbums(): Flow<List<Album>> = albums

    override fun observeAlbum(id: Int): Flow<DataResult<Album>> = albums.map { albums ->
        albums.find { it.id == id }
            ?.let { DataResult.Success(it) }
            ?: DataResult.Error(DataError.NOT_FOUND)
    }

    override suspend fun refreshAlbums(): DataResult<Unit> {
        // Simulate refresh delay
        delay(REFRESH_DURATION_MS.milliseconds)
        val remote = remoteAlbums
        if (refreshResult is DataResult.Success && remote != null) albums.value = remote
        return refreshResult
    }

    override suspend fun setFavorite(id: Int, isFavorite: Boolean) {
        favoriteChanges += id to isFavorite
        albums.update { albums -> albums.map { if (it.id == id) it.copy(isFavorite = isFavorite) else it } }
    }
}

private const val REFRESH_DURATION_MS = 1_000L

fun testAlbum(id: Int, isFavorite: Boolean = false) = Album(
    id = id,
    albumId = 1,
    title = "title $id",
    url = "https://example.com/$id.png",
    thumbnailUrl = "https://example.com/$id-thumb.png",
    isFavorite = isFavorite,
)
