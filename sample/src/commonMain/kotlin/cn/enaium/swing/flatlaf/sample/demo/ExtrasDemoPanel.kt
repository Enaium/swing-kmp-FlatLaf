package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JToggleButton
import cn.enaium.swing.theme.LocalSwingLookAndFeel

/**
 * The "Extras" tab from the FlatLaf demo.
 *
 * The original page uses flatlaf-extras. This KMP implementation draws the
 * equivalent three-state control and vector/colored icon demos with Compose.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExtrasDemoPanel() {
    val look = LocalSwingLookAndFeel.current
    var triState by remember { mutableIntStateOf(0) }
    var filter by remember { mutableStateOf(GalleryFilter.None) }
    val iconColor = remember(look.id, look.dark, filter) { galleryColors(look.id, look.dark, filter) }

    DemoPage {
        DemoHeading("Extras")
        DemoHint("The components on this page correspond to the FlatLaf extras library.")
        DemoDivider()

        DemoSection("TriStateCheckBox") {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TriStateCheckBox(
                    state = triState,
                    onClick = { triState = (triState + 1) % 3 },
                )
                JLabel("Three States")
                DemoHint(
                    when (triState) {
                        1 -> "CHECKED"
                        2 -> "INDETERMINATE"
                        else -> "UNCHECKED"
                    },
                )
            }
        }

        DemoSection(
            title = "SVG Icons",
            hint = "The icons may change colors when switching to another theme.",
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                itemVerticalAlignment = Alignment.CenterVertically,
            ) {
                GalleryArt.icons.forEach { GalleryIcon(it, iconColor) }
            }
        }

        DemoSection(
            title = "Color filters",
            hint = "Color filters can also be applied to icons, globally or per instance.",
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JLabel("Rainbow color filter")
                RainbowInformationIcon()
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JLabel("Global icon color filter")
                JToggleButton(
                    text = "Toggle RED",
                    selected = filter == GalleryFilter.Red,
                    onSelectedChange = { filter = if (it) GalleryFilter.Red else GalleryFilter.None },
                )
                JToggleButton(
                    text = "Toggle brighter",
                    selected = filter == GalleryFilter.Brighter,
                    onSelectedChange = { filter = if (it) GalleryFilter.Brighter else GalleryFilter.None },
                )
            }
        }

        DemoDivider()
        DemoHint("Switch themes in the right sidebar to see the vector colors and surfaces update.")
        JButton("Reset color filters", {
            filter = GalleryFilter.None
        }, minWidth = 150.dp)
    }
}

@Composable
private fun TriStateCheckBox(
    state: Int,
    onClick: () -> Unit,
    boxSize: Dp = 15.dp,
) {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    val shape = RoundedCornerShape(if (look.flat) 3.dp else 0.dp)
    Box(
        modifier = Modifier
            .size(boxSize)
            .clip(shape)
            .background(colors.fieldBackground)
            .clickable(onClick = onClick)
            .drawBehind {
                val stroke = 1.dp.toPx()
                val radius = if (look.flat) 3.dp.toPx() else 0f
                drawRoundRect(
                    color = colors.fieldBorder,
                    topLeft = Offset(stroke / 2f, stroke / 2f),
                    size = androidx.compose.ui.geometry.Size(
                        this.size.width - stroke,
                        this.size.height - stroke,
                    ),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(radius, radius),
                    style = Stroke(stroke),
                )
                if (state == 1) {
                    val markStroke = 1.8.dp.toPx()
                    drawLine(
                        color = colors.accent,
                        start = Offset(this.size.width * 0.22f, this.size.height * 0.54f),
                        end = Offset(this.size.width * 0.42f, this.size.height * 0.73f),
                        strokeWidth = markStroke,
                    )
                    drawLine(
                        color = colors.accent,
                        start = Offset(this.size.width * 0.42f, this.size.height * 0.73f),
                        end = Offset(this.size.width * 0.79f, this.size.height * 0.29f),
                        strokeWidth = markStroke,
                    )
                } else if (state == 2) {
                    drawLine(
                        color = colors.accent,
                        start = Offset(this.size.width * 0.25f, this.size.height * 0.5f),
                        end = Offset(this.size.width * 0.75f, this.size.height * 0.5f),
                        strokeWidth = 2.dp.toPx(),
                    )
                }
            },
    )
}

@Composable
private fun RainbowInformationIcon() {
    val animation = rememberInfiniteTransition(label = "flatlaf-extras-rainbow")
    // ExtrasPanel advances the HSB hue one of 255 steps every 30 milliseconds.
    val phase by animation.animateFloat(
        initialValue = 0f,
        targetValue = 255f,
        animationSpec = infiniteRepeatable(tween(255 * 30, easing = LinearEasing), RepeatMode.Restart),
        label = "hue",
    )
    GalleryIcon(GalleryArt.informationDialog) {
        Color.hsv(((phase.toInt() + 1) % 255) * (360f / 255), 1f, 1f)
    }
}
