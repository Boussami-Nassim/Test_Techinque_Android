package fr.leboncoin.data.repository

import fr.leboncoin.data.local.dao.AlbumDao
import fr.leboncoin.data.local.dao.FavoriteDao
import fr.leboncoin.data.local.entity.FavoriteEntity
import fr.leboncoin.data.mapper.toDomain
import fr.leboncoin.data.mapper.toEntity
import fr.leboncoin.data.remote.api.AlbumApiService
import fr.leboncoin.data.remote.safeApiCall
import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.repository.AlbumRepository
import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class AlbumRepositoryImpl(
    private val albumApiService: AlbumApiService,
    private val albumDao: AlbumDao,
    private val favoriteDao: FavoriteDao,
    private val dispatcher: CoroutineDispatcher,
) : AlbumRepository {

    override fun observeAlbums(): Flow<List<Album>> =
        albumDao.observeAll()
            .map { entities -> entities.map { it.toDomain() } }
            .flowOn(dispatcher)

    override fun observeAlbum(id: Int): Flow<DataResult<Album>> =
        albumDao.observeById(id)
            .map { entity ->
                entity?.let { DataResult.Success(it.toDomain()) } ?: DataResult.Error(DataError.NOT_FOUND)
            }
            .flowOn(dispatcher)

    override suspend fun refreshAlbums(): DataResult<Unit> = safeApiCall {
        val albums = albumApiService.getAlbums()
        val entities = withContext(dispatcher) { albums.map { it.toEntity() } }
        albumDao.replaceAll(entities)
    }

    override suspend fun setFavorite(id: Int, isFavorite: Boolean) {
        if (isFavorite) {
            favoriteDao.insert(FavoriteEntity(id = id, addedAt = System.currentTimeMillis()))
        } else {
            favoriteDao.deleteById(id)
        }
    }
}
