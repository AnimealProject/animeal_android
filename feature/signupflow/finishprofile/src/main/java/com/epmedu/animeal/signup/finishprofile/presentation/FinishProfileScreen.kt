package com.epmedu.animeal.signup.finishprofile.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.epmedu.animeal.common.route.MainRoute
import com.epmedu.animeal.common.route.SignUpRoute
import com.epmedu.animeal.extensions.currentOrThrow
import com.epmedu.animeal.foundation.effect.DisplayedEffect
import com.epmedu.animeal.navigation.navigator.LocalNavigator
import com.epmedu.animeal.navigation.navigator.Navigator
import com.epmedu.animeal.signup.finishprofile.presentation.FinishProfileScreenEvent.NavigatedToNextDestination
import com.epmedu.animeal.signup.finishprofile.presentation.FinishProfileScreenEvent.ScreenDisplayed
import com.epmedu.animeal.signup.finishprofile.presentation.viewmodel.FinishProfileNextDestination.EnterCode
import com.epmedu.animeal.signup.finishprofile.presentation.viewmodel.FinishProfileNextDestination.Onboarding
import com.epmedu.animeal.signup.finishprofile.presentation.viewmodel.FinishProfileNextDestination.Tabs
import com.epmedu.animeal.signup.finishprofile.presentation.viewmodel.FinishProfileViewModel
import com.epmedu.animeal.signup.finishprofile.presentation.viewmodel.NotificationsPermissionState

@Composable
fun FinishProfileScreen() {
    val viewModel: FinishProfileViewModel = hiltViewModel()
    val navigator = LocalNavigator.currentOrThrow
    val state by viewModel.stateFlow.collectAsState()
    val focusRequester = remember { FocusRequester() }
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ ->
        viewModel.onNotificationPermissionResult()
    }

    LaunchedEffect(state.nextDestination) {
        when (state.nextDestination) {
            Onboarding -> navigator.popBackStackOrNavigate(SignUpRoute.Onboarding.name)
            Tabs -> navigator.navigateToTabs()
            EnterCode -> navigator.navigate(SignUpRoute.EnterCode.name)
            else -> {}
        }

        if (state.nextDestination != null) viewModel.handleScreenEvents(NavigatedToNextDestination)
    }

    DisplayedEffect {
        viewModel.handleScreenEvents(ScreenDisplayed)
    }

    FinishProfileScreenUI(
        state = state,
        focusRequester = focusRequester,
        onEvent = viewModel::handleScreenEvents
    )

    LaunchedEffect(state.notificationsPermissionState) {
        if (state.notificationsPermissionState == NotificationsPermissionState.Shown) {
            var dialogShown = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val permission = Manifest.permission.POST_NOTIFICATIONS
                if (ContextCompat.checkSelfPermission(
                        context,
                        permission
                    ) != PackageManager.PERMISSION_GRANTED
                ) {
                    permissionLauncher.launch(permission)
                    dialogShown = true
                }
            }

            if (!dialogShown) {
                viewModel.onNotificationPermissionResult()
            }
        }
    }
}

private fun Navigator.navigateToTabs() {
    parent?.navigate(MainRoute.Tabs.name) {
        popUpTo(MainRoute.SignUp.name) {
            inclusive = true
        }
    }
}