package com.example.productsStore.core.ui.component.navigation.bars.bottom

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.example.productsStore.navigation.ScreenObject

@Composable
fun BottomNavigationBar(
    currentDestination: NavKey?,
    onNavigate: (ScreenObject.BottomScreen) -> Unit,
) {
    Row(
        modifier = Modifier
            .padding(start = 64.dp, end = 64.dp, bottom = 24.dp)
            .navigationBarsPadding()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.surface, CircleShape)
            .border(
                width =  2.dp,
                color = MaterialTheme.colorScheme.onSurface,
                shape = CircleShape,
            )
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ScreenObject.BottomScreen.items.forEach { screen ->
            val isSelected = currentDestination?.let { destination ->
                destination::class == screen::class
            } ?: false

            BottomNavigationBarItem(
                screen = screen,
                isSelected = isSelected,
                onClick = {
                    onNavigate(screen)
                },
                modifier = Modifier.weight(1f),
            )
        }
    }
}
