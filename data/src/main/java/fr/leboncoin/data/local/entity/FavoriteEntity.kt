package fr.leboncoin.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A favorite album, stored apart from [AlbumEntity] and without a foreign key so a refresh never
 * removes it. [id] is the album's id ([AlbumEntity.id]).
 */
@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: Int,
    val addedAt: Long,
)
