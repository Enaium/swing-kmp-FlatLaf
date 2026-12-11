package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.theme.LocalSwingLookAndFeel

enum class DemoTabIconPlacement { Top, Bottom, Leading, Trailing }
enum class DemoTabAreaAlignment { Leading, Center, Trailing, Fill }
enum class DemoTabWidthMode { Preferred, Equal, Compact, IconOnly }
enum class DemoTabTitleAlignment { Leading, Center, Trailing }

/**
 * Sample-level tab strip used to demonstrate the FlatLaf tab options that are
 * not exposed by the core JTabbedPane (icon placement, area alignment, width
 * mode, title alignment, card/underline type and separators).
 */
@Composable
fun DemoTabStrip(
    tabs: List<String>,
    icons: List<String>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    iconPlacement: DemoTabIconPlacement = DemoTabIconPlacement.Leading,
    areaAlignment: DemoTabAreaAlignment = DemoTabAreaAlignment.Leading,
    widthMode: DemoTabWidthMode = DemoTabWidthMode.Preferred,
    titleAlignment: DemoTabTitleAlignment = DemoTabTitleAlignment.Center,
    minTabWidth: Dp? = null,
    maxTabWidth: Dp? = null,
    card: Boolean = false,
    separators: Boolean = false,
) {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    val textMeasurer = rememberTextMeasurer()
    val density = androidx.compose.ui.platform.LocalDensity.current
    val titleWidths = tabs.map { title ->
        val widthPx = textMeasurer.measure(
            text = title,
            style = androidx.compose.ui.text.TextStyle(
                fontSize = look.metrics.fontSize,
                fontWeight = look.metrics.fontWeight,
                fontFamily = look.metrics.fontFamily,
            ),
        ).size.width
        with(density) { widthPx.toDp() } + 34.dp
    }
    val equalWidth = titleWidths.maxOrNull() ?: 100.dp
    val selected = selectedIndex.coerceIn(0, tabs.lastIndex.coerceAtLeast(0))
    val arrivals = when (areaAlignment) {
        DemoTabAreaAlignment.Leading -> Arrangement.Start
        DemoTabAreaAlignment.Center -> Arrangement.Center
        DemoTabAreaAlignment.Trailing -> Arrangement.End
        DemoTabAreaAlignment.Fill -> Arrangement.Start
    }

    Column(modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.tabBackground),
            horizontalArrangement = arrivals,
            verticalAlignment = Alignment.Bottom,
        ) {
            tabs.forEachIndexed { index, title ->
                val isSelected = index == selected
                val visibleTitle = when (widthMode) {
                    DemoTabWidthMode.Compact, DemoTabWidthMode.IconOnly -> ""
                    else -> title
                }
                val showIcon = true
                val tabWidth = when (widthMode) {
                    DemoTabWidthMode.Preferred -> titleWidths[index]
                    DemoTabWidthMode.Equal -> equalWidth
                    DemoTabWidthMode.Compact -> 42.dp
                    DemoTabWidthMode.IconOnly -> 38.dp
                }.let { base ->
                    var width = base
                    if (minTabWidth != null) width = width.coerceAtLeast(minTabWidth)
                    if (maxTabWidth != null) width = width.coerceAtMost(maxTabWidth)
                    width
                }
                val widthModifier = if (areaAlignment == DemoTabAreaAlignment.Fill) {
                    Modifier.weight(1f)
                } else {
                    Modifier.width(tabWidth)
                }
                Box(
                    modifier = widthModifier
                        .height(if (look.flat) 32.dp else 27.dp)
                        .padding(end = if (separators) 1.dp else 0.dp)
                        .clip(
                            if (card && isSelected) {
                                RoundedCornerShape(topStart = 5.dp, topEnd = 5.dp)
                            } else {
                                RoundedCornerShape(0.dp)
                            },
                        )
                        .background(
                            when {
                                isSelected && card -> colors.popupBackground
                                isSelected -> colors.tabSelectedBackground
                                else -> Color.Transparent
                            },
                        )
                        .clickable { onSelectedIndexChange(index) }
                        .drawBehind {
                            if (separators && index < tabs.lastIndex) {
                                drawLine(
                                    color = colors.tabBorder,
                                    start = Offset(size.width - 1f, 5.dp.toPx()),
                                    end = Offset(size.width - 1f, size.height - 5.dp.toPx()),
                                    strokeWidth = 1.dp.toPx(),
                                )
                            }
                            if (isSelected && !card) {
                                drawLine(
                                    color = colors.accent,
                                    start = Offset(0f, size.height - 3.dp.toPx()),
                                    end = Offset(size.width, size.height - 3.dp.toPx()),
                                    strokeWidth = 3.dp.toPx(),
                                )
                            }
                            if (isSelected && card) {
                                drawRect(
                                    color = colors.accent,
                                    topLeft = Offset(0f, 0f),
                                    size = androidx.compose.ui.geometry.Size(size.width, 2.dp.toPx()),
                                )
                            }
                        }
                        .padding(horizontal = if (widthMode == DemoTabWidthMode.Compact) 5.dp else 8.dp),
                    contentAlignment = when (titleAlignment) {
                        DemoTabTitleAlignment.Leading -> Alignment.CenterStart
                        DemoTabTitleAlignment.Trailing -> Alignment.CenterEnd
                        else -> Alignment.Center
                    },
                ) {
                    TabLabel(
                        title = visibleTitle,
                        icon = icons.getOrNull(index).orEmpty().takeIf { showIcon },
                        iconPlacement = iconPlacement,
                        selected = isSelected,
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
                .background(colors.panelBackground)
                .drawBehind {
                    if (card) {
                        drawLine(
                            color = colors.border,
                            start = Offset(0f, 1.dp.toPx()),
                            end = Offset(size.width, 1.dp.toPx()),
                            strokeWidth = 1.dp.toPx(),
                        )
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            JLabel(
                text = tabs.getOrElse(selected) { "" } + " content",
                fontSize = 12.sp,
                color = colors.disabledForeground,
            )
        }
    }
}

@Composable
private fun TabLabel(
    title: String,
    icon: String?,
    iconPlacement: DemoTabIconPlacement,
    selected: Boolean,
) {
    val look = LocalSwingLookAndFeel.current
    val color = if (selected) look.colors.tabSelectedForeground else look.colors.foreground
    val iconLabel: @Composable () -> Unit = {
        if (icon != null) {
            JLabel(icon, fontSize = 12.sp, color = color, fontWeight = FontWeight.Bold)
        }
    }
    val titleLabel: @Composable () -> Unit = {
        if (title.isNotEmpty()) {
            JLabel(
                text = title,
                fontSize = look.metrics.fontSize,
                fontWeight = FontWeight.Normal,
                color = color,
                maxLines = 1,
            )
        }
    }
    when (iconPlacement) {
        DemoTabIconPlacement.Top -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
            iconLabel()
            titleLabel()
        }
        DemoTabIconPlacement.Bottom -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
            titleLabel()
            iconLabel()
        }
        DemoTabIconPlacement.Leading -> Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            iconLabel()
            titleLabel()
        }
        DemoTabIconPlacement.Trailing -> Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            titleLabel()
            iconLabel()
        }
    }
}
