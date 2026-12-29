package com.elmoshy.aetoolbox.feature.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.AeLocale
import com.elmoshy.aetoolbox.core.ui.component.AeCard
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun SettingsScreen(
    currentLanguage: String,
    onOpenLanguage: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val languageLabel = when (currentLanguage) {
        AeLocale.ARABIC -> stringResource(R.string.lang_arabic)
        AeLocale.ENGLISH -> stringResource(R.string.lang_english)
        else -> stringResource(R.string.lang_system)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AeDimens.pagePadding),
        verticalArrangement = Arrangement.spacedBy(AeDimens.cardGap)
    ) {
        Text(
            text = stringResource(R.string.nav_settings),
            style = AeType.display,
            color = AeColors.textPrimary
        )
        AeCard(modifier = Modifier.clickable(onClick = onOpenLanguage)) {
            Text(
                text = stringResource(R.string.settings_language),
                style = AeType.title,
                color = AeColors.textPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = languageLabel,
                style = AeType.label,
                color = AeColors.textSecondary
            )
        }
        AeCard(modifier = Modifier.clickable(onClick = onOpenAbout)) {
            Text(
                text = stringResource(R.string.settings_about),
                style = AeType.title,
                color = AeColors.textPrimary
            )
        }
    }
}
