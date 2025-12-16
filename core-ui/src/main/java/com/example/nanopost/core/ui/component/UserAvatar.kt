package com.example.nanopost.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.nanopost.core.ui.theme.NanoPostTheme

@Composable
fun UserAvatar(
    userInitials: String,
    avatarSize: AvatarSize,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(avatarSize.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary)
            .clickable { onClick() },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = userInitials,
            style = avatarSize.textStyle(),
            color = MaterialTheme.colorScheme.onPrimary,
        )
    }
}

@Composable
fun AvatarSize.textStyle(): TextStyle =
    when (this) {
        AvatarSize.SMALL -> MaterialTheme.typography.titleSmall
        AvatarSize.MEDIUM -> MaterialTheme.typography.titleMedium
        AvatarSize.LARGE -> MaterialTheme.typography.titleLarge
    }

enum class AvatarSize(val dp: Dp) {
    SMALL(30.dp),
    MEDIUM(40.dp),
    LARGE(64.dp),
}

@Preview
@Composable
fun UserAvatarPreview() {
    NanoPostTheme {
        UserAvatar(
            userInitials = "AH",
            avatarSize = AvatarSize.MEDIUM,
            onClick = {},
        )
    }
}