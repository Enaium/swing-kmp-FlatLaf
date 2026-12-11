package cn.enaium.swing.flatlaf

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cn.enaium.swing.theme.SwingColors
import cn.enaium.swing.theme.SwingComboButtonStyle
import cn.enaium.swing.theme.SwingLookAndFeel

/**
 * A FlatLaf theme with the category label used by the FlatLaf demo themes panel.
 *
 * The demo groups the built-in themes under `Core Themes`, un-categorized
 * IntelliJ themes under `IntelliJ Themes`, and theme packs under their pack
 * name (for example `Material Theme UI Lite`).
 */
@Immutable
data class FlatLafThemeInfo(
    val name: String,
    val category: String,
    val dark: Boolean,
    val lookAndFeel: SwingLookAndFeel,
) {
    val id: String get() = lookAndFeel.id
}

/** Compact palette extracted from a FlatLaf IntelliJ theme definition. */
internal data class IntellijPalette(
    val bg: Long,
    val fg: Long,
    val dis: Long,
    val field: Long,
    val fborder: Long,
    val button: Long,
    val bhover: Long,
    val bpressed: Long,
    val border: Long,
    val accent: Long,
    val sel: Long,
    val selfg: Long,
    val menubg: Long,
    val menusel: Long,
    val popup: Long,
    val thead: Long,
    val alt: Long,
    val sthumb: Long,
    val strack: Long,
    val tooltip: Long,
    val progress: Long,
    val slider: Long,
    val panel: Long = bg,
    val defaultButton: Long = accent,
    val defaultButtonForeground: Long = selfg,
    val defaultButtonHover: Long,
    val defaultButtonPressed: Long,
    val defaultButtonBorder: Long = defaultButton,
    val inactiveSelection: Long,
    val inactiveForeground: Long = fg,
    val progressTrack: Long,
    val sliderUnfilledTrack: Long,
    val sliderThumb: Long = slider,
    val sliderThumbBorder: Long = 0L,
    val textFieldArc: Int = 0,
)

internal fun intellijTheme(
    id: String,
    name: String,
    category: String,
    dark: Boolean,
    palette: IntellijPalette,
): FlatLafThemeInfo {
    val background = Color(palette.bg)
    val foreground = Color(palette.fg)
    val disabled = Color(palette.dis)
    val button = Color(palette.button)
    val hover = Color(palette.bhover)
    val pressed = Color(palette.bpressed)
    val border = Color(palette.border)
    val accent = Color(palette.accent)
    val selection = Color(palette.sel)
    val selectionForeground = Color(palette.selfg)
    val menu = Color(palette.menubg)
    val menuSelection = Color(palette.menusel)
    val popup = Color(palette.popup)
    val field = Color(palette.field)
    val tableHeader = Color(palette.thead)
    val alternate = Color(palette.alt)
    val scrollThumb = Color(palette.sthumb)
    val scrollTrack = Color(palette.strack)
    val tooltip = Color(palette.tooltip)
    val progress = Color(palette.progress)
    val slider = Color(palette.slider)

    val lookAndFeel = SwingLookAndFeel(
        id = id,
        name = name,
        dark = dark,
        colors = SwingColors(
            background = background,
            foreground = foreground,
            disabledForeground = disabled,
            panelBackground = Color(palette.panel),
            controlBackground = button,
            controlHighlight = background.blend(Color.White, 0.18f),
            controlShadow = border,
            controlDarkShadow = background.blend(Color.Black, 0.18f),
            buttonBackground = button,
            buttonGradientStart = button,
            buttonGradientHighlight = button,
            buttonGradientEnd = button,
            buttonHoverBackground = hover,
            buttonPressedBackground = pressed,
            buttonBorder = border,
            buttonFocusedBorder = accent,
            defaultButtonBackground = Color(palette.defaultButton),
            defaultButtonForeground = Color(palette.defaultButtonForeground),
            defaultButtonHoverBackground = Color(palette.defaultButtonHover),
            defaultButtonPressedBackground = Color(palette.defaultButtonPressed),
            defaultButtonBorder = Color(palette.defaultButtonBorder),
            fieldBackground = field,
            fieldForeground = foreground,
            fieldBorder = Color(palette.fborder),
            fieldFocusedBorder = accent,
            selectionBackground = selection,
            selectionForeground = selectionForeground,
            inactiveSelectionBackground = Color(palette.inactiveSelection),
            inactiveSelectionForeground = Color(palette.inactiveForeground),
            focusColor = accent,
            border = border,
            menuBackground = menu,
            menuForeground = foreground,
            menuHoverBackground = menu.blend(foreground, 0.09f),
            menuSelectionBackground = menuSelection,
            menuSelectionForeground = selectionForeground,
            menuAcceleratorForeground = foreground.blend(background, 0.35f),
            menuBarBackground = menu,
            popupBackground = popup,
            popupBorder = border,
            tooltipBackground = tooltip,
            tooltipForeground = foreground,
            tooltipBorder = border,
            tabBackground = background,
            tabSelectedBackground = popup,
            tabSelectedForeground = foreground,
            tabHoverBackground = background.blend(foreground, 0.06f),
            tabBorder = border,
            scrollbarTrack = scrollTrack,
            scrollbarThumb = scrollThumb,
            scrollbarThumbHover = scrollThumb.blend(foreground, 0.18f),
            progressTrack = Color(palette.progressTrack),
            progressBar = progress,
            sliderTrack = slider,
            sliderUnfilledTrack = Color(palette.sliderUnfilledTrack),
            sliderThumb = Color(palette.sliderThumb),
            sliderThumbBorder = Color(palette.sliderThumbBorder),
            tableHeaderBackground = tableHeader,
            tableHeaderForeground = foreground,
            tableHeaderBorder = border,
            tableGrid = background.blend(foreground, 0.12f),
            alternateRowBackground = alternate,
            treeLine = background.blend(foreground, 0.2f),
            icon = foreground.blend(background, 0.18f),
            link = accent,
            accent = accent,
            titleBarBackground = background,
            titleBarForeground = foreground,
            titleBarInactiveBackground = background,
            titleBarInactiveForeground = disabled,
            windowBorder = border,
            desktopBackground = background.blend(Color.Black, 0.06f),
            error = if (dark) Color(0xFFE5534B) else Color(0xFFD83B3B),
            warning = Color(0xFFE2A53A),
            success = if (dark) Color(0xFF14DC92) else Color(0xFF14A46E),
            info = accent,
        ),
        metrics = flatMetrics().copy(
            fieldCornerRadius = 5.dp,
            textFieldCornerRadius = (palette.textFieldArc / 2f).dp,
            defaultButtonFontWeight = FontWeight.Bold,
        ),
        style = flatStyle().copy(filledDefaultButtons = true, comboButtonStyle = SwingComboButtonStyle.Triangle),
    )
    return FlatLafThemeInfo(name = name, category = category, dark = dark, lookAndFeel = lookAndFeel)
}

private fun Color.blend(other: Color, fraction: Float): Color {
    val t = fraction.coerceIn(0f, 1f)
    return Color(
        red = red + (other.red - red) * t,
        green = green + (other.green - green) * t,
        blue = blue + (other.blue - blue) * t,
        alpha = 1f,
    )
}
