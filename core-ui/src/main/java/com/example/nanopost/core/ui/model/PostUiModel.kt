package com.example.nanopost.core.ui.model

data class PostUiModel(
    val authorId: Int,
    val authorName: String,
    val authorInitials: String,
    val postId: Int,
    val publishedAt: String,
    val text: String,
    val imageUrl: String,
    val likesCount: String,
    val isLiked: Boolean,
)