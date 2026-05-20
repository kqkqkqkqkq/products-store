package com.example.productsStore.feature.cart.main.impl.state

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.productsStore.R
import com.example.productsStore.feature.cart.main.api.CartMainContent
import com.example.productsStore.feature.cart.main.api.model.CartUio
import com.example.productsStore.feature.cart.main.impl.component.CartItem

@Composable
fun CartMainStateContent(
    content: CartMainContent,
    onCartChange: (CartUio?) -> Unit,
    onCreateCart: (CartUio) -> Unit,
    onDeleteCart: (CartUio) -> Unit,
) {
    val scrollState = rememberLazyListState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeContent,
        containerColor = MaterialTheme.colorScheme.background,
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            state = scrollState,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.Start,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = stringResource(R.string.cart_screen_title),
                            modifier = Modifier
                                .padding(end = 8.dp),
                            color = MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        IconButton(
                            onClick = {
                                showDialog = true
                            },
                            modifier = Modifier.size(40.dp),
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_add),
                                contentDescription = "Add cart fab icon",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.fillMaxSize(),
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .background(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.shapes.large,
                            )
                    )
                }
            }
            items(content.carts) { cart ->
                CartItem(
                    cart = cart,
                    onDeleteProduct = {},
                    onDeleteCart = onDeleteCart,
                )
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                onCartChange(null)
            },
            title = {
                Text(
                    text = stringResource(R.string.cart_title_hint),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleMedium,
                )
            },
            text = {
                OutlinedTextField(
                    value = content.cartToCreate?.title.orEmpty(),
                    onValueChange = { newTitle ->
                        val updatedCart = content.cartToCreate?.copy(title = newTitle)
                            ?: CartUio(title = newTitle)
                        onCartChange(updatedCart)
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.cart_title_hint),
                            color = MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        cursorColor = MaterialTheme.colorScheme.primary,
                    ),
                )
            },
            shape = MaterialTheme.shapes.medium,
            containerColor = MaterialTheme.colorScheme.surface,
            confirmButton = {
                val createButtonBorderColor =
                    if (!content.cartToCreate?.title.isNullOrBlank()) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.surface
                val createButtonTextColor =
                    if (!content.cartToCreate?.title.isNullOrBlank()) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface

                OutlinedButton(
                    onClick = {
                        if (!content.cartToCreate?.title.isNullOrBlank()) {
                            onCreateCart(requireNotNull(content.cartToCreate))
                            showDialog = false
                            onCartChange(null)
                        }
                    },
                    enabled = !content.cartToCreate?.title.isNullOrBlank(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ),
                    border = BorderStroke(2.dp, createButtonBorderColor),
                ) {
                    Text(
                        text = stringResource(R.string.create),
                        color = createButtonTextColor,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        onCartChange(null)
                    }
                ) {
                    Text(
                        text = stringResource(R.string.close),
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        )
    }
}
