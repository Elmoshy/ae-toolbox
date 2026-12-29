package com.elmoshy.aetoolbox.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.elmoshy.aetoolbox.BuildConfig
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.component.AeCard
import com.elmoshy.aetoolbox.core.ui.component.AeTopBar
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun AboutScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        AeTopBar(
            title = stringResource(R.string.settings_about),
            onBack = onBack
        )
        Column(
            modifier = Modifier.padding(AeDimens.pagePadding),
            verticalArrangement = Arrangement.spacedBy(AeDimens.cardGap)
        ) {
            AeCard {
                Text(
                    text = stringResource(R.string.about_version, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                    style = AeType.title,
                    color = AeColors.textPrimary
                )
            }
            AeCard {
                Text(
                    text = stringResource(R.string.about_notice),
                    style = AeType.body,
                    color = AeColors.textSecondary
                )
            }
        }
    }
}
