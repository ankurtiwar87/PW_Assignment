package com.example.pw_assignment.presentation.Navigation

import kotlinx.serialization.Serializable

sealed interface AppScreens {

   @Serializable
    data object SignIn : AppScreens

    @Serializable
    data object Home : AppScreens

    @Serializable
    data object Notification  : AppScreens
}