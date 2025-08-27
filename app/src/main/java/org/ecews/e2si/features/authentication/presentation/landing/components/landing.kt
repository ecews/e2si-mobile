import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

@Composable
fun LandingScreen () {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                val path = Path()
                val x = size.width
                val y = size.height
                val center = size.center
                path.apply {
                    lineTo((x / 2.7).toFloat(), 0f)
                    cubicTo(
                        x1 = x,
                        y1 = center.y / 3,
                        x2 = x,
                        y2 = center.y,
                        x3 = 0f,
                        y3 = center.y
                    )
                    moveTo(0f, 0f)
                }
                drawPath(path = path, color = Color.Magenta)
            }
    ) {
        Column (
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                "Hello Compose!",
                modifier = Modifier
                    .drawWithCache {
                        val brush = Brush.linearGradient(
                            listOf(
                                Color(0xFF9E82F0),
                                Color(0xFF42A5F5)
                            )
                        )
                        onDrawBehind {
                            drawRoundRect(
                                brush,
                                cornerRadius = CornerRadius(10.dp.toPx())
                            )
                        }
                    }.padding(horizontal = 10.dp, vertical = 10.dp)
            )
        }
    }
}