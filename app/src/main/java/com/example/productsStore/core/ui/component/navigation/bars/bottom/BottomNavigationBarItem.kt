package com.example.productsStore.core.ui.component.navigation.bars.bottom

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.productsStore.navigation.ScreenObject

val NAVIGATION_BAR_HEIGHT = 48.dp
val NAVIGATION_BAR_PADDING = 12.dp

@Composable
fun BottomNavigationBarItem(
    screen: ScreenObject.BottomScreen,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {

    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.onSurface else Color.Transparent
    val contentColor = if (isSelected) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurface

    Box(
        modifier = modifier
            .height(NAVIGATION_BAR_HEIGHT)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable {
                onClick()
            },
    ) {
        Row(
            modifier = Modifier
                .padding(NAVIGATION_BAR_PADDING),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                painter = painterResource(id = screen.iconRes),
                contentDescription = "Bottom navigation icon",
                tint = contentColor,
                modifier = Modifier.size(24.dp),
            )
            AnimatedVisibility(visible = isSelected) {
                Text(
                    text = stringResource(screen.labelRes),
                    color = contentColor,
                    style = MaterialTheme.typography.titleSmall,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
