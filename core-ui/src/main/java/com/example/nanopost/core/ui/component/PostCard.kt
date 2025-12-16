package com.example.nanopost.core.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nanopost.core.ui.R
import com.example.nanopost.core.ui.model.PostUiModel
import com.example.nanopost.core.ui.theme.NanoPostTheme

@Composable
fun PostCard(
    post: PostUiModel,
    onPostAuthorClick: () -> Unit,
    onPostClick: () -> Unit,
    onLikeButtonClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        onClick = onPostClick,
    ) {
        Column {
            Row(modifier = Modifier.padding(16.dp)) {
                UserAvatar(
                    userInitials = post.authorInitials,
                    avatarSize = AvatarSize.MEDIUM,
                    onClick = onPostAuthorClick,
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .padding(start = 16.dp)
                ) {
                    Text(
                        text = post.authorName,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) {
                            onPostAuthorClick()
                        }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = post.publishedAt,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
            )
            Text(
                text = post.text,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(16.dp),
            )
            Image(
                painter = painterResource(R.drawable.image_placeholder),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth(),
            )
            ActionOutlinedButton(
                text = post.likesCount,
                onClick = onLikeButtonClick,
                modifier = Modifier.padding(16.dp),
                icon = painterResource(R.drawable.ic_like),
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
fun PostCardPreview() {
    NanoPostTheme {
        PostCard(
            post = PostUiModel(
                authorId = 1,
                authorName = "Yoga With Sarah",
                authorInitials = "YW",
                postId = 1,
                publishedAt = "Apr 10, 2025",
                text = "Morning practice by the beach. There's something magical about doing yoga with the sound of waves in the background. Feeling centered and grateful.",
                imageUrl = "",
                likesCount = "44",
                isLiked = false,
            ),
            onPostAuthorClick = {},
            onPostClick = {},
            onLikeButtonClick = {},
        )
    }
}