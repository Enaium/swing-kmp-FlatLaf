package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

/** Tiny vector icons used by the FlatLaf demo text fields. */
internal object DemoIcons {
    fun search(color: Color): Painter = StokeIcon(color) {
        val stroke = 1.5.dp.toPx()
        drawCircle(
            color = color,
            radius = size.minDimension * 0.29f,
            center = Offset(size.width * 0.43f, size.height * 0.43f),
            style = Stroke(stroke),
        )
        drawLine(
            color = color,
            start = Offset(size.width * 0.64f, size.height * 0.64f),
            end = Offset(size.width * 0.82f, size.height * 0.82f),
            strokeWidth = stroke,
        )
    }

    fun user(color: Color): Painter = StokeIcon(color) {
        val stroke = 1.4.dp.toPx()
        drawCircle(
            color = color,
            radius = size.minDimension * 0.18f,
            center = Offset(size.width * 0.5f, size.height * 0.31f),
            style = Stroke(stroke),
        )
        drawArc(
            color = color,
            startAngle = 200f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(size.width * 0.22f, size.height * 0.48f),
            size = Size(size.width * 0.56f, size.height * 0.5f),
            style = Stroke(stroke),
        )
    }

    fun bookmark(color: Color): Painter = StokeIcon(color) {
        val stroke = 1.4.dp.toPx()
        val path = Path().apply {
            moveTo(size.width * 0.3f, size.height * 0.14f)
            lineTo(size.width * 0.7f, size.height * 0.14f)
            lineTo(size.width * 0.7f, size.height * 0.84f)
            lineTo(size.width * 0.5f, size.height * 0.68f)
            lineTo(size.width * 0.3f, size.height * 0.84f)
            close()
        }
        drawPath(path, color, style = Stroke(stroke))
    }

    fun dot(color: Color): Painter = StokeIcon(color) {
        drawCircle(color = color, radius = size.minDimension * 0.28f)
    }
}

private class StokeIcon(
    private val color: Color,
    private val block: DrawScope.() -> Unit,
) : Painter() {
    override val intrinsicSize: Size = Size(16f, 16f)

    override fun DrawScope.onDraw() {
        block()
    }
}
