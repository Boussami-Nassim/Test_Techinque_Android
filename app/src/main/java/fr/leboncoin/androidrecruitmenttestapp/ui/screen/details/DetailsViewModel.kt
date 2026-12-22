package fr.leboncoin.androidrecruitmenttestapp.ui.screen.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.leboncoin.domain.repository.AlbumRepository
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: AlbumRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    private var albumId: Int? = null
    private var observeJob: Job? = null

    fun observeAlbum(albumId: Int) {
        if (this.albumId == albumId) return
        this.albumId = albumId
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            repository.observeAlbum(albumId).collect { result ->
                _uiState.value = when (result) {
                    is DataResult.Success -> DetailsUiState.Success(result.data)
                    is DataResult.Error -> DetailsUiState.Error(result.error)
                }
            }
        }
    }

    fun onFavoriteChanged(isFavorite: Boolean) {
        val albumId = albumId ?: return
        viewModelScope.launch {
            repository.setFavorite(albumId, isFavorite)
        }
    }
}
