package com.example.nanopost.feature.feed.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.nanopost.feature.feed.ui.FeedScreen

fun NavGraphBuilder.feedScreen(
    navigateToProfileScreen: (userId: Int) -> Unit,
) {
    composable(FeedDestinations.FEED_ROUTE) {
        FeedScreen(navigateToProfileScreen)
    }
}

object FeedDestinations {
    const val FEED_ROUTE = "feed"
}