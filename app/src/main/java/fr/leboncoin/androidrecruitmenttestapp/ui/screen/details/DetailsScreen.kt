package fr.leboncoin.androidrecruitmenttestapp.ui.screen.details

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adevinta.spark.components.scaffold.Scaffold
import fr.leboncoin.androidrecruitmenttestapp.ui.component.ErrorContent
import fr.leboncoin.androidrecruitmenttestapp.ui.component.LoadingContent
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.details.component.AlbumDetailsContent
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.details.component.DetailsTopBar

@Composable
fun DetailsScreen(
    albumId: Int,
    viewModel: DetailsViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Runs again after rotation; observeAlbum ignores an id it is already observing.
    LaunchedEffect(albumId) { viewModel.observeAlbum(albumId) }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            DetailsTopBar(
                onBack = onBack,
                isFavorite = (uiState as? DetailsUiState.Success)?.album?.isFavorite,
                onFavoriteChange = viewModel::onFavoriteChanged,
            )
        },
    ) { contentPadding ->
        when (val state = uiState) {
            DetailsUiState.Loading -> LoadingContent(contentPadding)
            // No Retry: the album is missing from the local database, retrying can't bring it back.
            is DetailsUiState.Error -> ErrorContent(
                error = state.error,
                contentPadding = contentPadding,
            )
            is DetailsUiState.Success -> AlbumDetailsContent(
                album = state.album,
                contentPadding = contentPadding,
            )
        }
    }
}
