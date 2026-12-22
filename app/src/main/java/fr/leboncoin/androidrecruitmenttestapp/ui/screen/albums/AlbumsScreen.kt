package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adevinta.spark.components.scaffold.Scaffold
import com.adevinta.spark.components.snackbars.SnackbarHost
import com.adevinta.spark.components.snackbars.SnackbarHostState
import fr.leboncoin.androidrecruitmenttestapp.ui.component.DataErrorSnackbarEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.component.ErrorContent
import fr.leboncoin.androidrecruitmenttestapp.ui.component.LoadingContent
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component.AlbumsContent
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component.AlbumsTopBar
import fr.leboncoin.domain.model.Album

@Composable
fun AlbumsScreen(
    viewModel: AlbumsViewModel,
    onItemSelected : (Album) -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    // Refresh failed while cached albums are on screen: keep them and show the error in a snackbar.
    DataErrorSnackbarEffect(
        error = (uiState as? AlbumsUiState.Success)?.refreshError,
        hostState = snackbarHostState,
        onRetry = viewModel::refresh,
        onShown = viewModel::onRefreshErrorShown,
    )

    Scaffold(
        modifier = modifier,
        topBar = { AlbumsTopBar() },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    ) { contentPadding ->
        when (val state = uiState) {
            AlbumsUiState.Loading -> LoadingContent(contentPadding)
            is AlbumsUiState.Error -> ErrorContent(
                error = state.error,
                contentPadding = contentPadding,
                onRetry = viewModel::refresh,
            )
            is AlbumsUiState.Success -> AlbumsContent(
                albums = state.albums,
                filter = state.filter,
                onFilterSelected = viewModel::onFilterSelected,
                onItemSelected = onItemSelected,
                onFavoriteChange = viewModel::onFavoriteChanged,
                contentPadding = contentPadding,
            )
        }
    }
}
