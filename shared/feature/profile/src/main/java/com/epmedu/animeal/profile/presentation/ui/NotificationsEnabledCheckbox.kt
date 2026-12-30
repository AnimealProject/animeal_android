package com.epmedu.animeal.profile.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.epmedu.animeal.extensions.testTagAsResourceId
import com.epmedu.animeal.foundation.checkbox.AnimealSquareCheckbox
import com.epmedu.animeal.foundation.preview.AnimealPreview
import com.epmedu.animeal.foundation.theme.AnimealTheme
import com.epmedu.animeal.resources.R

@Composable
internal fun NotificationsEnabledCheckbox(
    value: Boolean,
    isEnabled: Boolean,
    onValueChange: (Boolean) -> Unit
) {
    AnimealSquareCheckbox(
        modifier = Modifier
            .testTagAsResourceId("profile_notifications_enabled"),
        isChecked = value,
        isEnabled = isEnabled,
        onCheckedChange = onValueChange,
        label = stringResource(id = R.string.profile_notifications_enabled)
    )
}

@AnimealPreview
@Composable
private fun NotificationsEnabledCheckboxPreview() {
    AnimealTheme {
        Column {
            NotificationsEnabledCheckbox(
                value = false,
                isEnabled = false,
                onValueChange = {},
            )
            Divider()
            NotificationsEnabledCheckbox(
                value = false,
                isEnabled = true,
                onValueChange = {},
            )
            Divider()
            NotificationsEnabledCheckbox(
                value = true,
                isEnabled = false,
                onValueChange = {},
            )
            Divider()
            NotificationsEnabledCheckbox(
                value = true,
                isEnabled = true,
                onValueChange = {},
            )
        }
    }
}