package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.components.appbar.TopAppBar
import fr.leboncoin.androidrecruitmenttestapp.R

@OptIn(ExperimentalMaterial3Api::class, ExperimentalSparkApi::class)
@Composable
internal fun AlbumsTopBar() {
    TopAppBar(title = { Text(text = stringResource(R.string.albums_title)) })
}
