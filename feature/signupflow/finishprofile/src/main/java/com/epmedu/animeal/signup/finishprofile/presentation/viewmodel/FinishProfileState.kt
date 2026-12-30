package com.epmedu.animeal.signup.finishprofile.presentation.viewmodel

import com.epmedu.animeal.profile.presentation.viewmodel.ProfileInputFormState

enum class NotificationsPermissionState {
    Hide,
    Shown,
    Answered
}

data class FinishProfileState(
    val profileInputFormState: ProfileInputFormState = ProfileInputFormState(),
    val isDoneButtonEnabled: Boolean = false,
    val nextDestination: FinishProfileNextDestination? = null,
    val notificationsPermissionState: NotificationsPermissionState = NotificationsPermissionState.Hide,
)
