package fr.leboncoin.domain.repository

import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.flow.Flow

interface AlbumRepository {

    /** Albums from the local database, the app's single source of truth. */
    fun observeAlbums(): Flow<List<Album>>

    /** One album from the local database; emits [DataError.NOT_FOUND] when it isn't stored. */
    fun observeAlbum(id: Int): Flow<DataResult<Album>>

    /** Fetches albums from the API and replaces the local copy; the local data is kept on failure. */
    suspend fun refreshAlbums(): DataResult<Unit>

    /** Adds or removes the album with this [id] from the local favorites. */
    suspend fun setFavorite(id: Int, isFavorite: Boolean)
}
