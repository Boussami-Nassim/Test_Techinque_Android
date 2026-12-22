package fr.leboncoin.data.mapper

import fr.leboncoin.data.local.entity.AlbumEntity
import fr.leboncoin.data.local.entity.AlbumWithFavorite
import fr.leboncoin.data.remote.model.AlbumDto
import fr.leboncoin.domain.model.Album
import org.junit.Assert.assertEquals
import org.junit.Test

class AlbumMapperTest {

    @Test
    fun `dto to entity copies every field`() {
        val dto = AlbumDto(
            id = 1,
            albumId = 2,
            title = "title",
            url = "https://example.com/1.png",
            thumbnailUrl = "https://example.com/1-thumb.png",
        )

        val entity = dto.toEntity()

        assertEquals(
            AlbumEntity(
                id = 1,
                albumId = 2,
                title = "title",
                url = "https://example.com/1.png",
                thumbnailUrl = "https://example.com/1-thumb.png",
            ),
            entity,
        )
    }

    @Test
    fun `album with favorite to domain carries the favorite flag`() {
        val row = AlbumWithFavorite(
            album = AlbumEntity(
                id = 1,
                albumId = 2,
                title = "title",
                url = "https://example.com/1.png",
                thumbnailUrl = "https://example.com/1-thumb.png",
            ),
            isFavorite = true,
        )

        val album = row.toDomain()

        assertEquals(
            Album(
                id = 1,
                albumId = 2,
                title = "title",
                url = "https://example.com/1.png",
                thumbnailUrl = "https://example.com/1-thumb.png",
                isFavorite = true,
            ),
            album,
        )
    }
}
