package com.example.nanopost

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.nanopost.feature.feed.navigation.FeedDestinations
import com.example.nanopost.feature.feed.navigation.feedScreen
import com.example.nanopost.feature.profile.navigation.navigateToProfileScreen
import com.example.nanopost.feature.profile.navigation.profileScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = FeedDestinations.FEED_ROUTE
    ) {
        feedScreen(navController::navigateToProfileScreen)
        profileScreen(navController::popBackStack)
    }
}