package fr.leboncoin.androidrecruitmenttestapp.ui.screen.details

import fr.leboncoin.androidrecruitmenttestapp.testutil.FakeAlbumRepository
import fr.leboncoin.androidrecruitmenttestapp.testutil.MainDispatcherRule
import fr.leboncoin.androidrecruitmenttestapp.testutil.testAlbum
import fr.leboncoin.domain.result.DataError
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DetailsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeAlbumRepository()

    @Test
    fun `observing a stored album shows it`() = runTest {
        repository.albums.value = listOf(testAlbum(1))
        val viewModel = DetailsViewModel(repository)

        viewModel.observeAlbum(1)
        advanceUntilIdle()

        assertEquals(DetailsUiState.Success(testAlbum(1)), viewModel.uiState.value)
    }

    @Test
    fun `observing a missing album shows not found`() = runTest {
        val viewModel = DetailsViewModel(repository)

        viewModel.observeAlbum(42)
        advanceUntilIdle()

        assertEquals(DetailsUiState.Error(DataError.NOT_FOUND), viewModel.uiState.value)
    }

    @Test
    fun `album changes in the repository update the state`() = runTest {
        repository.albums.value = listOf(testAlbum(1))
        val viewModel = DetailsViewModel(repository)
        viewModel.observeAlbum(1)
        advanceUntilIdle()

        repository.albums.value = listOf(testAlbum(1, isFavorite = true))
        advanceUntilIdle()

        assertEquals(DetailsUiState.Success(testAlbum(1, isFavorite = true)), viewModel.uiState.value)
    }
}
