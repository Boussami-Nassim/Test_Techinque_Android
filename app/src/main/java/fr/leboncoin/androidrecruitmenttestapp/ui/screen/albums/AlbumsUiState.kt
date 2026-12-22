package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums

import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.result.DataError

sealed interface AlbumsUiState {
    data object Loading : AlbumsUiState

    /**
     * Albums from the local database, already narrowed by [filter];
     * [refreshError] is set when the last refresh failed.
     */
    data class Success(
        val albums: List<Album>,
        val filter: AlbumsFilter = AlbumsFilter.ALL,
        val refreshError: DataError? = null,
    ) : AlbumsUiState

    data class Error(val error: DataError) : AlbumsUiState
}
