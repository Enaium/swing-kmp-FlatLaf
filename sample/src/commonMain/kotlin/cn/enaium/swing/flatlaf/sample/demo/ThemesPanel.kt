package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.components.JComboBox
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JScrollPane
import cn.enaium.swing.components.JSeparator
import cn.enaium.swing.flatlaf.FlatLaf
import cn.enaium.swing.flatlaf.FlatLafThemeInfo
import cn.enaium.swing.theme.LocalSwingLookAndFeel

/**
 * The right-hand theme list from the FlatLaf demo.
 *
 * Core FlatLaf themes, the empty "Current Directory" section and every
 * bundled IntelliJ theme/theme pack are grouped exactly like the upstream
 * `IJThemesPanel`.
 */
@Composable
fun ThemesPanel(
    selected: FlatLafThemeInfo,
    onSelect: (FlatLafThemeInfo) -> Unit,
    modifier: Modifier = Modifier,
) {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    var filter by remember { mutableIntStateOf(0) }
    val scroll = rememberScrollState()
    val all = remember { FlatLaf.catalog }
    val visible = remember(filter) {
        when (filter) {
            1 -> all.filter { !it.dark }
            2 -> all.filter { it.dark }
            else -> all
        }
    }

    Column(modifier) {
        Column(Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            JLabel(
                text = "Themes",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
            )
            JLabel(
                text = "${visible.size} of ${all.size} FlatLaf themes",
                fontSize = look.metrics.smallFontSize,
                fontWeight = FontWeight.Normal,
                color = colors.disabledForeground,
                modifier = Modifier.padding(top = 2.dp, bottom = 7.dp),
            )
            JComboBox(
                items = listOf("All Themes", "Light Themes", "Dark Themes"),
                selectedIndex = filter,
                onSelectedIndexChange = { filter = it },
                modifier = Modifier.fillMaxWidth(),
            )
        }
        JSeparator()
        JScrollPane(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            border = null,
            verticalScrollState = scroll,
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 7.dp, vertical = 7.dp),
                verticalArrangement = Arrangement.spacedBy(1.dp),
            ) {
                var lastCategory: String? = null
                visible.forEach { info ->
                    if (info.category != lastCategory) {
                        if (lastCategory == "Core Themes") {
                            ThemeCategory("Current Directory")
                            DemoHint(
                                "No .theme.json files in the current directory.",
                                Modifier.padding(start = 7.dp, bottom = 4.dp),
                            )
                        }
                        ThemeCategory(info.category)
                        lastCategory = info.category
                    }
                    ThemeRow(
                        info = info,
                        selected = info.id == selected.id,
                        onClick = { onSelect(info) },
                    )
                }
                if (lastCategory == "Core Themes") {
                    ThemeCategory("Current Directory")
                    DemoHint(
                        "No .theme.json files in the current directory.",
                        Modifier.padding(start = 7.dp, bottom = 4.dp),
                    )
                }
            }
        }
        JSeparator()
    }
}

@Composable
private fun ThemeCategory(title: String) {
    val look = LocalSwingLookAndFeel.current
    JLabel(
        text = title,
        modifier = Modifier.padding(start = 4.dp, top = 9.dp, bottom = 3.dp),
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = look.colors.disabledForeground,
    )
}

@Composable
private fun ThemeRow(
    info: FlatLafThemeInfo,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val background = when {
        selected -> colors.menuSelectionBackground
        hovered -> colors.menuHoverBackground
        else -> Color.Transparent
    }
    val foreground = if (selected) colors.menuSelectionForeground else colors.foreground
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(themeRowHeight(look.metrics.listRowHeight))
            .clip(RoundedCornerShape(if (look.flat) 4.dp else 0.dp))
            .background(background)
            .hoverable(interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 7.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            JLabel(
                text = info.name,
                fontSize = look.metrics.fontSize,
                fontWeight = FontWeight.Normal,
                color = foreground,
            )
            if (info.dark) {
                JLabel(
                    text = "dark",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal,
                    color = if (selected) foreground.copy(alpha = 0.8f) else colors.disabledForeground,
                )
            }
        }
    }
}

private fun themeRowHeight(rowHeight: androidx.compose.ui.unit.Dp) =
    rowHeight.coerceAtLeast(24.dp)
