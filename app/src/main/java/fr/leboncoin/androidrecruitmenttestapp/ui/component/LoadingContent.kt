package fr.leboncoin.androidrecruitmenttestapp.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import com.adevinta.spark.components.progress.Spinner

@Composable
fun LoadingContent(contentPadding: PaddingValues) {
    CenteredContent(contentPadding) {
        Spinner()
    }
}
