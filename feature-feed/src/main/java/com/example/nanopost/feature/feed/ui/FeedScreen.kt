package com.example.nanopost.feature.feed.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nanopost.core.ui.component.PostCard
import com.example.nanopost.core.ui.model.PostUiModel
import com.example.nanopost.core.ui.theme.NanoPostTheme
import com.example.nanopost.feature.feed.ui.component.SearchBar

@Composable
fun FeedScreen(
    navigateToProfileScreen: (userId: Int) -> Unit,
    viewModel: FeedViewModel = hiltViewModel(),
) {
    FeedScreen(
        viewState = viewModel.viewState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onCurrentUserClick = navigateToProfileScreen,
        onPostAuthorClick = navigateToProfileScreen,
        onPostClick = {},
        onLikeClick = viewModel::onLikeButtonClick,
    )
}

@Composable
fun FeedScreen(
    viewState: FeedViewState,
    onSearchQueryChange: (String) -> Unit,
    onCurrentUserClick: (userId: Int) -> Unit,
    onPostAuthorClick: (userId: Int) -> Unit,
    onPostClick: (postId: Int) -> Unit,
    onLikeClick: (postId: Int) -> Unit,
) {
    val statusBarInset = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(statusBarInset + 16.dp + 28.dp)
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    top = 28.dp + 16.dp,
                    end = 16.dp,
                    bottom = 16.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(count = viewState.posts.size) { index ->
                    val post = viewState.posts[index]
                    PostCard(
                        post = post,
                        onPostAuthorClick = { onPostAuthorClick(post.authorId) },
                        onPostClick = { onPostClick(post.postId) },
                        onLikeButtonClick = { onLikeClick(post.postId) },
                    )
                }
            }
        }
        SearchBar(
            searchQuery = viewState.searchQuery,
            currentUserInitials = viewState.currentUserInitials,
            onSearchQueryChange = onSearchQueryChange,
            onCurrentUserClick = { onCurrentUserClick(viewState.currentUserId) },
            modifier = Modifier
                .padding(
                    PaddingValues(
                        start = 16.dp,
                        top = statusBarInset + 16.dp,
                        end = 16.dp,
                        bottom = 0.dp,
                    )
                ),
        )
    }
}

@Preview
@Composable
fun FeedScreenPreview() {

    val posts = listOf(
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

    NanoPostTheme {
        FeedScreen(
            viewState = FeedViewState(
                searchQuery = "",
                currentUserId = 4,
                currentUserInitials = "ND",
                posts = posts
            ),
            onSearchQueryChange = {},
            onCurrentUserClick = {},
            onPostAuthorClick = {},
            onPostClick = {},
            onLikeClick = {},
        )
    }
}