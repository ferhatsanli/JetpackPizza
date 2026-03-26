import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.rememberWindowState
import java.awt.Toolkit


class DefWinState {
    val screenWidth = Toolkit.getDefaultToolkit().screenSize.width
    val screenHeight = Toolkit.getDefaultToolkit().screenSize.height
    val windowWidth = 430
    val windowHeight = 765
    @Composable
    fun create(): WindowState {


        val position = WindowPosition.Absolute(
            x = (screenWidth - windowWidth - 50).dp,
            y = ((screenHeight - windowHeight) / 2).dp
        )

        return rememberWindowState(
            width = windowWidth.dp,
            height = windowHeight.dp,
            placement = WindowPlacement.Floating,
            position = position
        )
    }

}

// the if block prevents -0.00 result, makes it 0.00
fun Float.to2Digits(): String = String.format("%.2f", if (this == 0.0f) 0.00f else this)
