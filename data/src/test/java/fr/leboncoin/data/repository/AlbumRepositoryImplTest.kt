package fr.leboncoin.data.repository

import fr.leboncoin.data.local.dao.AlbumDao
import fr.leboncoin.data.local.dao.FavoriteDao
import fr.leboncoin.data.local.entity.AlbumEntity
import fr.leboncoin.data.local.entity.AlbumWithFavorite
import fr.leboncoin.data.local.entity.FavoriteEntity
import fr.leboncoin.data.remote.api.AlbumApiService
import fr.leboncoin.data.remote.model.AlbumDto
import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class AlbumRepositoryImplTest {

    private val albumApiService = mockk<AlbumApiService>()
    private val albumDao = mockk<AlbumDao>(relaxUnitFun = true)
    private val favoriteDao = mockk<FavoriteDao>(relaxUnitFun = true)

    // The test dispatcher shares runTest's scheduler, so the mapping runs on virtual time.
    private fun TestScope.createRepository() = AlbumRepositoryImpl(
        albumApiService = albumApiService,
        albumDao = albumDao,
        favoriteDao = favoriteDao,
        dispatcher = StandardTestDispatcher(testScheduler),
    )

    @Test
    fun `refresh success stores the mapped albums`() = runTest {
        coEvery { albumApiService.getAlbums() } returns listOf(DTO_1, DTO_2)

        val result = createRepository().refreshAlbums()

        assertEquals(DataResult.Success(Unit), result)
        coVerify(exactly = 1) { albumDao.replaceAll(listOf(ENTITY_1, ENTITY_2)) }
    }

    @Test
    fun `refresh failure returns the error and keeps the cache`() = runTest {
        coEvery { albumApiService.getAlbums() } throws IOException("no connection")

        val result = createRepository().refreshAlbums()

        assertEquals(DataResult.Error(DataError.NETWORK), result)
        coVerify(exactly = 0) { albumDao.replaceAll(any()) }
    }

    @Test
    fun `observe albums maps rows to albums with their favorite flag`() = runTest {
        every { albumDao.observeAll() } returns flowOf(
            listOf(AlbumWithFavorite(ENTITY_1, isFavorite = true), AlbumWithFavorite(ENTITY_2, isFavorite = false)),
        )

        val albums = createRepository().observeAlbums().first()

        assertEquals(listOf(ALBUM_1.copy(isFavorite = true), ALBUM_2), albums)
    }

    @Test
    fun `observe album emits not found when the album isn't stored`() = runTest {
        every { albumDao.observeById(42) } returns flowOf(null)

        val result = createRepository().observeAlbum(42).first()

        assertEquals(DataResult.Error(DataError.NOT_FOUND), result)
    }

    @Test
    fun `adding a favorite inserts it with the album id`() = runTest {
        val favorite = slot<FavoriteEntity>()
        coEvery { favoriteDao.insert(capture(favorite)) } returns Unit

        createRepository().setFavorite(id = 1, isFavorite = true)

        assertEquals(1, favorite.captured.id)
        coVerify(exactly = 0) { favoriteDao.deleteById(any()) }
    }

    @Test
    fun `removing a favorite deletes it by album id`() = runTest {
        createRepository().setFavorite(id = 1, isFavorite = false)

        coVerify(exactly = 1) { favoriteDao.deleteById(1) }
        coVerify(exactly = 0) { favoriteDao.insert(any()) }
    }

    private companion object {
        val DTO_1 = AlbumDto(1, 1, "title 1", "https://example.com/1.png", "https://example.com/1-thumb.png")
        val DTO_2 = AlbumDto(2, 1, "title 2", "https://example.com/2.png", "https://example.com/2-thumb.png")
        val ENTITY_1 = AlbumEntity(1, 1, "title 1", "https://example.com/1.png", "https://example.com/1-thumb.png")
        val ENTITY_2 = AlbumEntity(2, 1, "title 2", "https://example.com/2.png", "https://example.com/2-thumb.png")
        val ALBUM_1 = Album(1, 1, "title 1", "https://example.com/1.png", "https://example.com/1-thumb.png", isFavorite = false)
        val ALBUM_2 = Album(2, 1, "title 2", "https://example.com/2.png", "https://example.com/2-thumb.png", isFavorite = false)
    }
}
