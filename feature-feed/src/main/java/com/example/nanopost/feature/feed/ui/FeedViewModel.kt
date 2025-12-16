package com.example.nanopost.feature.feed.ui

import androidx.lifecycle.ViewModel
import com.example.nanopost.core.ui.model.PostUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor() : ViewModel() {

    private val posts = listOf(
        PostUiModel(
            authorId = 1,
            authorInitials = "YW",
            authorName = "Yoga With Sarah",
            postId = 1,
            publishedAt = "Apr 10, 2025",
            text = "Morning practice by the beach. There's something magical about doing yoga with the sound of waves in the background. Feeling centered and grateful.",
            imageUrl = "",
            likesCount = "44",
            isLiked = false,
        ),
        PostUiModel(
            authorId = 2,
            authorInitials = "HT",
            authorName = "Happy Traveler",
            postId = 2,
            publishedAt = "Apr 12, 2025",
            text = "Had the most amazing hike today in the mountains! Nature never ceases to amaze me.\n#hiking #outdoors",
            imageUrl = "",
            likesCount = "15",
            isLiked = true,
        ),
        PostUiModel(
            authorId = 3,
            authorInitials = "AI",
            authorName = "Artist In Progress",
            postId = 3,
            publishedAt = "Apr 20, 2025",
            text = "Spent the whole weekend working on this portrait. Still not 100% happy with it, but I guess that's the artist's curse. What do you think?",
            imageUrl = "",
            likesCount = "12",
            isLiked = false,
        ),
    )

    val viewState = FeedViewState(
        searchQuery = "",
        currentUserId = 4,
        currentUserInitials = "ND",
        posts = posts
    )

    fun onSearchQueryChange(query: String) {

    }

    fun onLikeButtonClick(postId: Int) {

    }
}