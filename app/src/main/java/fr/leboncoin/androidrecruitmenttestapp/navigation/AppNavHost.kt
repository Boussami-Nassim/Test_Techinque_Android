package fr.leboncoin.androidrecruitmenttestapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.AlbumsScreen
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.details.DetailsScreen
import fr.leboncoin.androidrecruitmenttestapp.utils.AnalyticsHelper

@Composable
fun AppNavHost(
    analyticsHelper: AnalyticsHelper,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = AlbumsRoute,
        modifier = modifier,
    ) {
        composable<AlbumsRoute> {
            AlbumsScreen(
                viewModel = hiltViewModel(),
                onItemSelected = { album ->
                    analyticsHelper.trackSelection(album.id.toString())
                    navController.navigate(AlbumDetailRoute(albumId = album.id))
                },
            )
        }

        composable<AlbumDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<AlbumDetailRoute>()
            // Saved with this screen's state, so rotation and process death don't log the same visit twice.
            var screenViewTracked by rememberSaveable { mutableStateOf(false) }
            LaunchedEffect(Unit) {
                if (!screenViewTracked) {
                    analyticsHelper.trackScreenView("Details")
                    screenViewTracked = true
                }
            }

            DetailsScreen(
                albumId = route.albumId,
                viewModel = hiltViewModel(),
                onBack = dropUnlessResumed { navController.popBackStack() },
            )
        }
    }
}
