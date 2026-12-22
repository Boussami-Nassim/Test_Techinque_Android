package fr.leboncoin.androidrecruitmenttestapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.components.buttons.ButtonFilled
import fr.leboncoin.androidrecruitmenttestapp.R
import fr.leboncoin.domain.result.DataError

/** Full-screen error message, with a Retry button only when [onRetry] is given. */
@Composable
fun ErrorContent(
    error: DataError,
    contentPadding: PaddingValues,
    onRetry: (() -> Unit)? = null,
) {
    CenteredContent(contentPadding) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(error.toMessageRes()),
                style = SparkTheme.typography.body1,
                textAlign = TextAlign.Center,
            )
            if (onRetry != null) {
                ButtonFilled(
                    onClick = onRetry,
                    text = stringResource(R.string.action_retry),
                )
            }
        }
    }
}
