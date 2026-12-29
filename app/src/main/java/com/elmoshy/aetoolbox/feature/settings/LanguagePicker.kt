package com.elmoshy.aetoolbox.feature.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.AeLocale
import com.elmoshy.aetoolbox.core.ui.component.AeCard
import com.elmoshy.aetoolbox.core.ui.component.AeTopBar
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun LanguagePickerScreen(
    selected: String,
    onBack: () -> Unit,
    onSelect: (String) -> Unit
) {
    val options = listOf(
        AeLocale.SYSTEM to stringResource(R.string.lang_system),
        AeLocale.ENGLISH to stringResource(R.string.lang_english),
        AeLocale.ARABIC to stringResource(R.string.lang_arabic)
    )
    Column(modifier = Modifier.fillMaxSize()) {
        AeTopBar(
            title = stringResource(R.string.settings_language),
            onBack = onBack
        )
        Column(
            modifier = Modifier.padding(AeDimens.pagePadding),
            verticalArrangement = Arrangement.spacedBy(AeDimens.cardGap)
        ) {
            for ((code, label) in options) {
                AeCard(modifier = Modifier.clickable { onSelect(code) }) {
                    Text(
                        text = label,
                        style = AeType.title,
                        color = if (code == selected) AeColors.accent else AeColors.textPrimary
                    )
                }
            }
        }
    }
}
