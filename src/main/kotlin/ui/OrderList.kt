package ui

import Product
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
// key: Product, value: amount
fun OrderList(theList: Map<Product, Int>) {
    LazyColumn (
        modifier = Modifier
            .background(Color.Green)
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        items(
            items = theList.toList(),
            key = {it.first}
        ) { (prod, amount) ->
            Row (
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(text = prod.title)
                Text(text = "${prod.price*amount}")
            }
        }
    }
}