package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.repository.AlbumRepository
import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlbumsViewModel @Inject constructor(
    private val repository: AlbumRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<AlbumsUiState>(AlbumsUiState.Loading)
    val uiState: StateFlow<AlbumsUiState> = _uiState.asStateFlow()

    private var albums: List<Album> = emptyList()
    private var isRefreshing = false
    private var refreshError: DataError? = null
    private var filter = AlbumsFilter.ALL

    init {
        observeAlbums()
        // Once per ViewModel, so on each cold start; not on rotation or when coming back from details.
        refresh()
    }

    fun refresh() {
        if (isRefreshing) return
        isRefreshing = true
        refreshError = null
        updateUiState()

        viewModelScope.launch {
            when (val result = repository.refreshAlbums()) {
                is DataResult.Success -> {
                    if (albums.isEmpty()) albums = repository.observeAlbums().first()
                }

                is DataResult.Error -> refreshError = result.error
            }
            isRefreshing = false
            updateUiState()
        }
    }

    fun onRefreshErrorShown() {
        refreshError = null
        updateUiState()
    }

    fun onFilterSelected(filter: AlbumsFilter) {
        this.filter = filter
        updateUiState()
    }

    fun onFavoriteChanged(albumId: Int, isFavorite: Boolean) {
        viewModelScope.launch {
            repository.setFavorite(albumId, isFavorite)
        }
    }

    private fun observeAlbums() {
        viewModelScope.launch {
            repository.observeAlbums().collect { albums ->
                this@AlbumsViewModel.albums = albums
                updateUiState()
            }
        }
    }

    /** The only place deciding what the screen shows*/
    private fun updateUiState() {
        val error = refreshError
        _uiState.value = when {
            albums.isNotEmpty() -> AlbumsUiState.Success(
                albums = albums.filteredBy(filter),
                filter = filter,
                refreshError = error,
            )

            isRefreshing -> AlbumsUiState.Loading
            error != null -> AlbumsUiState.Error(error)
            else -> AlbumsUiState.Success(emptyList(), filter = filter)
        }
    }

    private fun List<Album>.filteredBy(filter: AlbumsFilter): List<Album> = when (filter) {
        AlbumsFilter.ALL -> this
        AlbumsFilter.FAVORITES -> filter { it.isFavorite }
    }
}
