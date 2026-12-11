package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.SwingScrollBarPolicy
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JScrollPane
import cn.enaium.swing.theme.LocalSwingLookAndFeel

/** Scrollable page used by every FlatLaf demo tab. */
@Composable
fun DemoPage(content: @Composable () -> Unit) {
    JScrollPane(
        modifier = Modifier.fillMaxSize(),
        horizontalScrollBarPolicy = SwingScrollBarPolicy.Never,
        border = null,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(LocalSwingLookAndFeel.current.colors.panelBackground)
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            content()
        }
    }
}

/** Section heading used by the FlatLaf demo. */
@Composable
fun DemoHeading(
    text: String,
    modifier: Modifier = Modifier,
) {
    val look = LocalSwingLookAndFeel.current
    JLabel(
        text = text,
        modifier = modifier,
        fontSize = (look.metrics.fontSize.value * 1.45f).sp,
        fontWeight = FontWeight.Bold,
        color = look.colors.foreground,
    )
}

/** Small muted hint text. */
@Composable
fun DemoHint(
    text: String,
    modifier: Modifier = Modifier,
) {
    val look = LocalSwingLookAndFeel.current
    JLabel(
        text = text,
        modifier = modifier,
        fontSize = look.metrics.smallFontSize,
        color = look.colors.disabledForeground,
        fontWeight = FontWeight.Normal,
    )
}

/**
 * A label + controls row. The label column matches the JFormDesigner layouts
 * of the original FlatLaf demo.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DemoRow(
    label: String,
    labelWidth: Dp = 160.dp,
    content: @Composable () -> Unit,
) {
    val look = LocalSwingLookAndFeel.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .width(labelWidth)
                .padding(top = 5.dp, end = 8.dp),
        ) {
            JLabel(
                text = label,
                fontSize = look.metrics.fontSize,
                fontWeight = look.metrics.fontWeight,
            )
        }
        FlowRow(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            content()
        }
    }
}

/** Row of labels grouped under a section. */
@Composable
fun DemoSection(
    title: String,
    hint: String? = null,
    content: @Composable () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        DemoHeading(title)
        if (hint != null) DemoHint(hint)
        content()
    }
}

/** A simple rounded surface used for the JPanel/FlatLaf rounding demos. */
@Composable
fun DemoRoundedBox(
    modifier: Modifier = Modifier,
    background: Color,
    corner: Dp = 16.dp,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(corner))
            .background(background),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

/** A colored panel used by the split-pane demos. */
@Composable
fun DemoColorPanel(
    color: Color,
    text: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(3.dp))
            .background(color),
        contentAlignment = Alignment.Center,
    ) {
        JLabel(
            text = text,
            color = Color.White,
            fontWeight = FontWeight.Bold,
        )
    }
}

/** A fixed-width field used to keep the demo columns aligned. */
val DemoFieldWidth: Dp = 154.dp

/** A small rounded text badge. */
@Composable
fun DemoBadge(
    text: String,
    background: Color,
    foreground: Color,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(background)
            .padding(horizontal = 10.dp, vertical = 3.dp),
    ) {
        JLabel(
            text = text,
            color = foreground,
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
        )
    }
}

/** Typography sample used by the Basic Components page. */
@Composable
fun DemoTypeSample(
    text: String,
    size: TextUnit,
    weight: FontWeight = FontWeight.Normal,
    family: FontFamily? = null,
) {
    val look = LocalSwingLookAndFeel.current
    JLabel(
        text = text,
        fontSize = size,
        fontWeight = weight,
        color = look.colors.foreground,
    )
}

/** A hairline used inside demo pages. */
@Composable
fun DemoDivider(modifier: Modifier = Modifier) {
    val look = LocalSwingLookAndFeel.current
    Box(
        modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(look.colors.border),
    )
}
