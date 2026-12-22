package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums

import fr.leboncoin.androidrecruitmenttestapp.testutil.FakeAlbumRepository
import fr.leboncoin.androidrecruitmenttestapp.testutil.MainDispatcherRule
import fr.leboncoin.androidrecruitmenttestapp.testutil.testAlbum
import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AlbumsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeAlbumRepository()

    @Test
    fun `first launch with an empty cache shows loading`() = runTest {
        val viewModel = AlbumsViewModel(repository)
        runCurrent() // starts init's coroutines; the refresh is still running

        assertEquals(AlbumsUiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `cached albums are shown while the refresh is running`() = runTest {
        repository.albums.value = listOf(testAlbum(1))

        val viewModel = AlbumsViewModel(repository)
        runCurrent()

        assertEquals(AlbumsUiState.Success(listOf(testAlbum(1))), viewModel.uiState.value)
    }

    @Test
    fun `refresh failure with an empty cache shows the error`() = runTest {
        repository.refreshResult = DataResult.Error(DataError.NETWORK)

        val viewModel = AlbumsViewModel(repository)
        advanceUntilIdle()

        assertEquals(AlbumsUiState.Error(DataError.NETWORK), viewModel.uiState.value)
    }

    @Test
    fun `refresh failure with a cache keeps the albums and reports the error once`() = runTest {
        repository.albums.value = listOf(testAlbum(1))
        repository.refreshResult = DataResult.Error(DataError.NETWORK)

        val viewModel = AlbumsViewModel(repository)
        advanceUntilIdle()

        assertEquals(
            AlbumsUiState.Success(listOf(testAlbum(1)), refreshError = DataError.NETWORK),
            viewModel.uiState.value,
        )

        viewModel.onRefreshErrorShown()

        assertEquals(AlbumsUiState.Success(listOf(testAlbum(1))), viewModel.uiState.value)
    }

    @Test
    fun `retry after an error shows the albums`() = runTest {
        repository.refreshResult = DataResult.Error(DataError.NETWORK)
        val viewModel = AlbumsViewModel(repository)
        advanceUntilIdle()

        repository.refreshResult = DataResult.Success(Unit)
        repository.remoteAlbums = listOf(testAlbum(1), testAlbum(2))
        viewModel.refresh()

        assertEquals(AlbumsUiState.Loading, viewModel.uiState.value)

        advanceUntilIdle()

        assertEquals(AlbumsUiState.Success(listOf(testAlbum(1), testAlbum(2))), viewModel.uiState.value)
    }

    @Test
    fun `favorites filter shows only favorites and all restores the full list`() = runTest {
        val albums = listOf(testAlbum(1), testAlbum(2, isFavorite = true))
        repository.albums.value = albums
        val viewModel = AlbumsViewModel(repository)
        advanceUntilIdle()

        viewModel.onFilterSelected(AlbumsFilter.FAVORITES)

        assertEquals(
            AlbumsUiState.Success(listOf(testAlbum(2, isFavorite = true)), filter = AlbumsFilter.FAVORITES),
            viewModel.uiState.value,
        )

        viewModel.onFilterSelected(AlbumsFilter.ALL)

        assertEquals(AlbumsUiState.Success(albums, filter = AlbumsFilter.ALL), viewModel.uiState.value)
    }

    @Test
    fun `favorites filter without favorites shows an empty list`() = runTest {
        repository.albums.value = listOf(testAlbum(1))
        val viewModel = AlbumsViewModel(repository)
        advanceUntilIdle()

        viewModel.onFilterSelected(AlbumsFilter.FAVORITES)

        assertEquals(
            AlbumsUiState.Success(emptyList(), filter = AlbumsFilter.FAVORITES),
            viewModel.uiState.value,
        )
    }

    @Test
    fun `favorite change is forwarded to the repository`() = runTest {
        repository.albums.value = listOf(testAlbum(1))
        val viewModel = AlbumsViewModel(repository)
        advanceUntilIdle()

        viewModel.onFavoriteChanged(albumId = 1, isFavorite = true)
        advanceUntilIdle()

        assertEquals(listOf(1 to true), repository.favoriteChanges)
    }
}
