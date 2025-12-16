package com.example.nanopost.feature.profile.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.nanopost.feature.profile.ui.ProfileScreen

fun NavGraphBuilder.profileScreen(
    navigateBack: () -> Unit,
) {
    composable(
        route = ProfileDestinations.PROFILE_ROUTE,
        arguments = listOf(
            navArgument(ProfileDestinations.ARG_USER_ID) {
                type = NavType.IntType
            }
        ),
    ) { backStackEntry ->
        val userId = backStackEntry.arguments!!.getInt(ProfileDestinations.ARG_USER_ID)
        ProfileScreen(
            userId = userId,
            navigateBack = navigateBack,
        )
    }
}

fun NavController.navigateToProfileScreen(userId: Int) {
    navigate(ProfileDestinations.createRoute(userId))
}

object ProfileDestinations {

    private const val BASE_ROUTE = "profile"
    const val ARG_USER_ID = "userId"
    const val PROFILE_ROUTE = "$BASE_ROUTE/{$ARG_USER_ID}"

    fun createRoute(userId: Int): String = "$BASE_ROUTE/$userId"
}