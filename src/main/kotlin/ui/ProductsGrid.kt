package ui

import Product
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun ProductsGrid(inputItems: List<Product>,
                 onProductClicked: (Product) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.background(MaterialTheme.colors.primary).fillMaxWidth()
    ) {
        items(inputItems) { item ->
            ProductCard(item, onProductClicked = onProductClicked)
        }
    }
}