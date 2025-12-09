package ui

import Product
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.loadImageBitmap
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import java.io.File

@Composable
fun ProductCard(prod: Product,
                onProductClicked: (Product) -> Unit = {}) {
    val img: ImageBitmap? = loadImage(prod.imgUri)
    Card (modifier = Modifier
        .height(100.dp)
        .padding(8.dp)
        .clickable {
            onProductClicked(prod)
        }
    ){
        Box (
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center

        ){
            img?.let {
                Image(
                    bitmap = img,
                    contentDescription = prod.title,
                    modifier = Modifier.size(80.dp)
                )
            }
            Text(prod.title, textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .background(Color.Gray.copy(alpha = 0.5f))
                    .fillMaxWidth())
        }
    }
}


fun loadImage(path: String): ImageBitmap? {
    return try {
        loadImageBitmap(File(path).inputStream())
    } catch (_: Exception) {
        null
    }
}
