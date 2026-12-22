package fr.leboncoin.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import fr.leboncoin.data.local.entity.AlbumEntity
import fr.leboncoin.data.local.entity.AlbumWithFavorite
import kotlinx.coroutines.flow.Flow

@Dao
abstract class AlbumDao {

    // Room watches both tables, so a favorite toggle re-emits these queries too.
    @Query("SELECT albums.*, $IS_FAVORITE FROM albums ORDER BY albums.id")
    abstract fun observeAll(): Flow<List<AlbumWithFavorite>>

    @Query("SELECT albums.*, $IS_FAVORITE FROM albums WHERE albums.id = :id")
    abstract fun observeById(id: Int): Flow<AlbumWithFavorite?>

    @Insert
    abstract suspend fun insertAll(albums: List<AlbumEntity>)

    @Query("DELETE FROM albums")
    abstract suspend fun deleteAll()

    // One transaction: observers get a single update, and a failure rolls back to the previous data.
    @Transaction
    open suspend fun replaceAll(albums: List<AlbumEntity>) {
        deleteAll()
        insertAll(albums)
    }
}

private const val IS_FAVORITE =
    "EXISTS(SELECT 1 FROM favorites WHERE favorites.id = albums.id) AS isFavorite"
