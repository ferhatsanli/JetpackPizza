import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
// AndroidX Compose Desktop için önizleme anotasyonunu içe aktarır; tasarım önizlemeleri için kullanılır.
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
// State delegasyonu için getValue destek fonksiyonunu içe aktarır.
import androidx.compose.runtime.mutableStateOf
// Değiştirilebilir state oluşturmak için kullanılan fonksiyonu içe aktarır.
import androidx.compose.runtime.remember
// Composable içinde state saklamak için remember fonksiyonunu içe aktarır.
import androidx.compose.runtime.setValue
// State delegasyonu için setValue destek fonksiyonunu içe aktarır.
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
// Masaüstü penceresi oluşturmak için gerekli Window fonksiyonunu içe aktarır.
import androidx.compose.ui.window.application
import ui.OrderList
import ui.ProductsGrid
import ui.TotalBar

lateinit var state: WindowState

// Compose Desktop uygulamasını başlatmak için application fonksiyonunu içe aktarır.
@Composable
@Preview
fun App() {
    // 'text' adlı bir state oluşturur, başlangıç değeri "Hello, World!"; remember ile Composable ömrü boyunca korunur.
    var text by remember { mutableStateOf("Hello, World!") }
    var subtotal by remember { mutableStateOf(0.0f)}
    val customerOrderList = remember { mutableStateMapOf<Product, Int>()}

    MaterialTheme {
        Column {
            ProductsGrid(Product.values().toList(), { prod ->
                text = "You chose ${prod.title}"
                subtotal += prod.price
                customerOrderList.apply {
                    this[prod] = (this[prod] ?: 0) + 1
                }
            })
            TotalBar(subtotal)
            Button(onClick = {
                text = "Hello, Desktop!"
            }) {
                Text(text)
            }
            OrderList(customerOrderList)
        }
    }
}

fun main() = application {
    // 430x765
    state = DefWinState().create()
    // main fonksiyonu; application ile Compose Desktop uygulaması başlatılır.
    Window(onCloseRequest = ::exitApplication, state = state, resizable = false) {
        // Uygulama için ana pencere oluşturulur; pencere kapatıldığında exitApplication çağrılır.
        App()
        // Önceden tanımlanmış App Composable'ı pencereye yerleştirir.
    }
}
