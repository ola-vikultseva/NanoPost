package com.example.nanopost.feature.feed.ui

import com.example.nanopost.core.ui.model.PostUiModel

data class FeedViewState(
    val searchQuery: String,
    val currentUserId: Int,
    val currentUserInitials: String,
    val posts: List<PostUiModel>,
)