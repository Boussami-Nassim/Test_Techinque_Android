package fr.leboncoin.androidrecruitmenttestapp.ui.screen.details

import fr.leboncoin.domain.model.Album
import fr.leboncoin.domain.result.DataError

sealed interface DetailsUiState {
    data object Loading : DetailsUiState
    data class Success(val album: Album) : DetailsUiState
    data class Error(val error: DataError) : DetailsUiState
}
