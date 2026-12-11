package cn.enaium.swing.flatlaf

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.theme.SwingColors
import cn.enaium.swing.theme.SwingComboButtonStyle
import cn.enaium.swing.theme.SwingControlStyle
import cn.enaium.swing.theme.SwingLookAndFeel
import cn.enaium.swing.theme.SwingMetrics

/**
 * FlatLaf themes for Swing KMP.
 *
 * This module is intentionally separate from the core library. The core only
 * ships native Metal/Metal Dark; importing a FlatLaf theme is opt-in.
 *
 * FlatLaf is a Java Swing look and feel by FormDev Software GmbH
 * (https://www.formdev.com/flatlaf/). These presets recreate its built-in
 * color schemes and flat painting dialect in the Swing KMP renderer.
 */
object FlatLaf {
    val Light: SwingLookAndFeel get() = FlatLightLaf
    val Dark: SwingLookAndFeel get() = FlatDarkLaf
    val IntelliJ: SwingLookAndFeel get() = FlatIntelliJLaf
    val Darcula: SwingLookAndFeel get() = FlatDarculaLaf
    val MacLight: SwingLookAndFeel get() = FlatMacLightLaf
    val MacDark: SwingLookAndFeel get() = FlatMacDarkLaf

    /** The six built-in FlatLaf themes. */
    val coreThemes: List<FlatLafThemeInfo> = listOf(
        FlatLafThemeInfo("FlatLaf Light", "Core Themes", false, FlatLightLaf),
        FlatLafThemeInfo("FlatLaf Dark", "Core Themes", true, FlatDarkLaf),
        FlatLafThemeInfo("FlatLaf IntelliJ", "Core Themes", false, FlatIntelliJLaf),
        FlatLafThemeInfo("FlatLaf Darcula", "Core Themes", true, FlatDarculaLaf),
        FlatLafThemeInfo("FlatLaf macOS Light", "Core Themes", false, FlatMacLightLaf),
        FlatLafThemeInfo("FlatLaf macOS Dark", "Core Themes", true, FlatMacDarkLaf),
    )

    /** All bundled IntelliJ themes and theme packs, grouped like the demo. */
    val intellijThemes: List<FlatLafThemeInfo>
        get() = IntellijFlatLafThemes.sortedWith(
            compareBy(
                { if (it.category == "IntelliJ Themes") 0 else 1 },
                { it.category },
                { it.name.lowercase() },
            ),
        )

    /** Every theme shown in the FlatLaf demo themes panel. */
    val catalog: List<FlatLafThemeInfo> get() = coreThemes + intellijThemes

    /** All FlatLaf themes in demo order. */
    val themes: List<SwingLookAndFeel> get() = catalog.map { it.lookAndFeel }

    /** Finds a theme by [SwingLookAndFeel.id]. */
    fun theme(id: String): FlatLafThemeInfo? = catalog.firstOrNull { it.id == id }
}

/** FlatLaf Light. */
val FlatLightLaf: SwingLookAndFeel = SwingLookAndFeel(
    id = "flat-light",
    name = "FlatLaf Light",
    dark = false,
    colors = flatColors(
        background = Color(0xFFF2F2F2),
        foreground = Color(0xFF000000),
        disabledForeground = Color(0xFF808080),
        componentBackground = Color(0xFFFFFFFF),
        buttonBackground = Color.White,
        buttonHover = Color(0xFFF7F7F7),
        buttonPressed = Color(0xFFE6E6E6),
        border = Color(0xFFC9C9C9),
        accent = Color(0xFF2675BF),
        focus = Color(0xFFA8CBEA),
        focusBorder = Color(0xFF7FB2E5),
        selectionForeground = Color(0xFFFFFFFF),
        inactiveSelection = Color(0xFFD3D3D3),
        menuBackground = Color(0xFFF7F7F7),
        menuHover = Color(0xFFDEDEDE),
        popupBackground = Color(0xFFF7F7F7),
        tooltipBackground = Color(0xFFF7F7F7),
        scrollbarThumb = Color(0xFFC2C2C2),
        scrollbarTrack = Color(0xFFF2F2F2),
        tableHeader = Color(0xFFF7F7F7),
        alternateRow = Color(0xFFF7F7F7),
        titleBar = Color(0xFFF2F2F2),
        titleBarForeground = Color(0xFF000000),
        dark = false,
    ),
    metrics = flatMetrics(),
    style = flatStyle(),
)

/** FlatLaf Dark. */
val FlatDarkLaf: SwingLookAndFeel = SwingLookAndFeel(
    id = "flat-dark",
    name = "FlatLaf Dark",
    dark = true,
    colors = flatColors(
        background = Color(0xFF3C3F41),
        foreground = Color(0xFFDDDDDD),
        disabledForeground = Color(0xFF7A7D7F),
        componentBackground = Color(0xFF454749),
        buttonBackground = Color(0xFF4E5052),
        buttonHover = Color(0xFF55585A),
        buttonPressed = Color(0xFF5D5F62),
        border = Color(0xFF5A5D5F),
        accent = Color(0xFF4B6EAF),
        focus = Color(0xFF5C82C0),
        focusBorder = Color(0xFF6E95D6),
        selectionForeground = Color(0xFFEEEEEE),
        inactiveSelection = Color(0xFF0F2A3D),
        menuBackground = Color(0xFF343638),
        menuHover = Color(0xFF4A4C4E),
        popupBackground = Color(0xFF3C3F41),
        tooltipBackground = Color(0xFF4B4E50),
        scrollbarThumb = Color(0xFF5C5F61),
        scrollbarTrack = Color(0xFF3C3F41),
        tableHeader = Color(0xFF3C3F41),
        alternateRow = Color(0xFF414446),
        titleBar = Color(0xFF3C3F41),
        titleBarForeground = Color(0xFFDDDDDD),
        dark = true,
    ),
    metrics = flatMetrics().copy(defaultButtonFontWeight = FontWeight.Bold),
    style = flatStyle().copy(filledDefaultButtons = true),
)

/** FlatLaf IntelliJ (filled toggles, accent default button, 2px focus). */
val FlatIntelliJLaf: SwingLookAndFeel = SwingLookAndFeel(
    id = "flat-intellij",
    name = "FlatLaf IntelliJ",
    dark = false,
    colors = FlatLightLaf.colors.copy(
        accent = Color(0xFF3574F0),
        selectionBackground = Color(0xFF3574F0),
        focusColor = Color(0xFF3574F0),
        fieldFocusedBorder = Color(0xFF3574F0),
        buttonFocusedBorder = Color(0xFF3574F0),
        defaultButtonBackground = Color(0xFF478AC9),
        defaultButtonHoverBackground = Color(0xFF3B82C6),
        defaultButtonPressedBackground = Color(0xFF3270AB),
        defaultButtonForeground = Color(0xFFFFFFFF),
        defaultButtonBorder = Color(0xFF3C75AB),
        link = Color(0xFF3574F0),
        menuSelectionBackground = Color(0xFF3574F0),
    ),
    metrics = flatMetrics().copy(focusWidth = 2.dp, defaultButtonFontWeight = FontWeight.Bold),
    style = flatStyle().copy(
        filledSelectionControls = true,
        filledDefaultButtons = true,
        comboButtonStyle = SwingComboButtonStyle.Triangle,
    ),
)

/** FlatLaf Darcula. */
val FlatDarculaLaf: SwingLookAndFeel = SwingLookAndFeel(
    id = "flat-darcula",
    name = "FlatLaf Darcula",
    dark = true,
    colors = FlatDarkLaf.colors.copy(
        accent = Color(0xFF4B6EAF),
        selectionBackground = Color(0xFF4B6EAF),
        focusColor = Color(0xFF5C82C0),
        fieldFocusedBorder = Color(0xFF5C82C0),
        buttonFocusedBorder = Color(0xFF5C82C0),
        progressBar = Color(0xFFC4C4C4),
        menuSelectionBackground = Color(0xFF4B6EAF),
    ),
    metrics = FlatDarkLaf.metrics.copy(focusWidth = 2.dp),
    style = FlatDarkLaf.style.copy(comboButtonStyle = SwingComboButtonStyle.Triangle),
)

/** FlatLaf macOS Light. */
val FlatMacLightLaf: SwingLookAndFeel = SwingLookAndFeel(
    id = "flat-mac-light",
    name = "FlatLaf macOS Light",
    dark = false,
    colors = FlatLightLaf.colors.copy(
        background = Color(0xFFECECEC),
        panelBackground = Color(0xFFECECEC),
        menuBarBackground = Color(0xFFECECEC),
        menuBackground = Color(0xFFF5F5F5),
        popupBackground = Color(0xFFF5F5F5),
        accent = Color(0xFF007AFF),
        selectionBackground = Color(0xFF005FE6),
        inactiveSelectionBackground = Color(0xFFDCDCDC),
        inactiveSelectionForeground = Color(0xFF262626),
        focusColor = Color(0xFF66A9FF),
        fieldFocusedBorder = Color(0xFF007AFF),
        buttonFocusedBorder = Color(0xFF66A9FF),
        defaultButtonBackground = Color(0xFF007AFF),
        defaultButtonForeground = Color(0xFFF6F6F6),
        defaultButtonHoverBackground = Color(0xFF0073F0),
        defaultButtonPressedBackground = Color(0xFF0062CC),
        defaultButtonBorder = Color(0xFF007AFF),
        progressTrack = Color(0xFFE9E9E9),
        progressBar = Color(0xFF007AFF),
        link = Color(0xFF007AFF),
        sliderTrack = Color(0xFF007AFF),
        sliderUnfilledTrack = Color(0xFFE4E4E4),
        sliderThumb = Color.White,
        sliderThumbBorder = Color(0x26000000),
        menuSelectionBackground = Color(0xFF007AFF),
        titleBarBackground = Color(0xFFE8E8E8),
        desktopBackground = Color(0xFFE8EDF2),
    ),
    metrics = macMetrics(),
    style = macStyle(),
)

/** FlatLaf macOS Dark. */
val FlatMacDarkLaf: SwingLookAndFeel = SwingLookAndFeel(
    id = "flat-mac-dark",
    name = "FlatLaf macOS Dark",
    dark = true,
    colors = FlatDarkLaf.colors.copy(
        background = Color(0xFF2B2B2B),
        panelBackground = Color(0xFF2B2B2B),
        menuBarBackground = Color(0xFF2B2B2B),
        menuBackground = Color(0xFF2B2B2B),
        popupBackground = Color(0xFF323232),
        fieldBackground = Color(0xFF3A3A3A),
        buttonBackground = Color(0xFF3A3A3A),
        buttonGradientStart = Color(0xFF3A3A3A),
        buttonGradientHighlight = Color(0xFF3A3A3A),
        buttonGradientEnd = Color(0xFF3A3A3A),
        buttonHoverBackground = Color(0xFF414141),
        buttonPressedBackground = Color(0xFF474747),
        tabSelectedBackground = Color(0xFF3A3A3A),
        tableHeaderBackground = Color(0xFF2B2B2B),
        alternateRowBackground = Color(0xFF323232),
        border = Color(0xFF4A4A4A),
        accent = Color(0xFF007AFF),
        selectionBackground = Color(0xFF0054CC),
        selectionForeground = Color.White,
        inactiveSelectionBackground = Color(0xFF464646),
        focusColor = Color(0xFF5EA8FF),
        fieldFocusedBorder = Color(0xFF0A84FF),
        buttonFocusedBorder = Color(0xFF5EA8FF),
        defaultButtonBackground = Color(0xFF007AFF),
        defaultButtonHoverBackground = Color(0xFF0F82FF),
        defaultButtonPressedBackground = Color(0xFF1F8AFF),
        defaultButtonForeground = Color(0xFFFFFFFF),
        defaultButtonBorder = Color(0xFF268EFF),
        progressBar = Color(0xFF007AFF),
        progressTrack = Color(0xFF323232),
        link = Color(0xFF5EA8FF),
        sliderTrack = Color(0xFF007AFF),
        sliderUnfilledTrack = Color(0xFF323232),
        sliderThumb = Color(0xFF8B8B8B),
        menuSelectionBackground = Color(0xFF0A84FF),
        titleBarBackground = Color(0xFF2B2B2B),
        desktopBackground = Color(0xFF1E1E1E),
    ),
    metrics = macMetrics(),
    style = macStyle(),
)

/** All FlatLaf themes, ready to install into an application's theme picker. */
val FlatLafThemes: List<SwingLookAndFeel>
    get() = FlatLaf.themes

internal fun flatStyle() = SwingControlStyle(
    flatSurfaces = true,
    filledSelectionControls = false,
    filledDefaultButtons = false,
    comboButtonStyle = SwingComboButtonStyle.Chevron,
    rotateVerticalTabLabels = false,
    tableShowHorizontalLines = false,
    tableShowVerticalLines = false,
    raisedSliderThumb = false,
)

internal fun flatMetrics(): SwingMetrics = SwingMetrics(
    fontSize = 13.sp,
    fontWeight = FontWeight.Normal,
    inputFontWeight = FontWeight.Normal,
    smallFontSize = 12.sp,
    controlHeight = 26.dp,
    buttonHeight = 28.dp,
    textFieldHeight = 26.dp,
    comboBoxHeight = 27.dp,
    spinnerHeight = 26.dp,
    menuRowHeight = 24.dp,
    menuBarHeight = 26.dp,
    tabHeight = 30.dp,
    scrollBarWidth = 12.dp,
    cornerRadius = 6.dp,
    fieldCornerRadius = 6.dp,
    textFieldCornerRadius = 0.dp,
    popupCornerRadius = 4.dp,
    borderWidth = 1.dp,
    focusWidth = 1.dp,
    horizontalPadding = 6.dp,
    buttonHorizontalPadding = 14.dp,
    checkboxSize = 15.dp,
    radioSize = 15.dp,
    splitDividerThickness = 7.dp,
    progressHeight = 4.dp,
    progressLength = 146.dp,
    progressCycleMillis = 4000,
    sliderTrackWidth = 2.dp,
    sliderThumbSize = 12.dp,
    treeRowHeight = 22.dp,
    listRowHeight = 22.dp,
    tableRowHeight = 20.dp,
    tableHeaderHeight = 26.dp,
)

private fun macMetrics() = flatMetrics().copy(
    fieldCornerRadius = 5.dp,
    focusWidth = 2.dp,
    defaultButtonFontWeight = FontWeight.Bold,
    sliderTrackWidth = 3.dp,
    sliderThumbSize = 14.dp,
)

private fun macStyle() = flatStyle().copy(
    filledSelectionControls = true,
    filledDefaultButtons = true,
    comboButtonStyle = SwingComboButtonStyle.PairedChevrons,
)

private fun flatColors(
    background: Color,
    foreground: Color,
    disabledForeground: Color,
    componentBackground: Color,
    buttonBackground: Color,
    buttonHover: Color,
    buttonPressed: Color,
    border: Color,
    accent: Color,
    focus: Color,
    focusBorder: Color,
    selectionForeground: Color,
    inactiveSelection: Color,
    menuBackground: Color,
    menuHover: Color,
    popupBackground: Color,
    tooltipBackground: Color,
    scrollbarThumb: Color,
    scrollbarTrack: Color,
    tableHeader: Color,
    alternateRow: Color,
    titleBar: Color,
    titleBarForeground: Color,
    dark: Boolean,
): SwingColors = SwingColors(
    background = background,
    foreground = foreground,
    disabledForeground = disabledForeground,
    panelBackground = background,
    controlBackground = componentBackground,
    controlHighlight = if (dark) Color(0xFF515456) else Color(0xFFFFFFFF),
    controlShadow = border,
    controlDarkShadow = if (dark) Color(0xFF2E3032) else Color(0xFFB0B0B0),
    buttonBackground = buttonBackground,
    buttonGradientStart = buttonBackground,
    buttonGradientHighlight = buttonBackground,
    buttonGradientEnd = buttonBackground,
    buttonHoverBackground = buttonHover,
    buttonPressedBackground = buttonPressed,
    buttonBorder = border,
    buttonFocusedBorder = focusBorder,
    defaultButtonBackground = if (dark) Color(0xFF375A81) else buttonBackground,
    defaultButtonForeground = foreground,
    defaultButtonHoverBackground = if (dark) Color(0xFF3C618C) else buttonHover,
    defaultButtonPressedBackground = if (dark) Color(0xFF406996) else buttonPressed,
    defaultButtonBorder = if (dark) Color(0xFF557394) else Color(0xFF4E9DE7),
    fieldBackground = componentBackground,
    fieldForeground = foreground,
    fieldBorder = border,
    fieldFocusedBorder = focusBorder,
    selectionBackground = accent,
    selectionForeground = selectionForeground,
    inactiveSelectionBackground = inactiveSelection,
    inactiveSelectionForeground = foreground,
    focusColor = focus,
    border = border,
    menuBackground = menuBackground,
    menuForeground = foreground,
    menuHoverBackground = menuHover,
    menuSelectionBackground = accent,
    menuSelectionForeground = selectionForeground,
    menuAcceleratorForeground = if (dark) Color(0xFFB4B6B8) else Color(0xFF7A7A7A),
    menuBarBackground = menuBackground,
    popupBackground = popupBackground,
    popupBorder = border,
    tooltipBackground = tooltipBackground,
    tooltipForeground = foreground,
    tooltipBorder = border,
    tabBackground = background,
    tabSelectedBackground = if (dark) Color(0xFF4A4D4F) else Color(0xFFFFFFFF),
    tabSelectedForeground = foreground,
    tabHoverBackground = if (dark) Color(0xFF454749) else Color(0xFFF7F7F7),
    tabBorder = border,
    scrollbarTrack = scrollbarTrack,
    scrollbarThumb = scrollbarThumb,
    scrollbarThumbHover = if (dark) Color(0xFF6B6E70) else Color(0xFFA8A8A8),
    progressTrack = if (dark) Color(0xFF505456) else Color(0xFFD1D1D1),
    progressBar = if (dark) Color(0xFF4C87C8) else Color(0xFF2285E1),
    sliderTrack = if (dark) Color(0xFF4C87C8) else Color(0xFF2285E1),
    sliderUnfilledTrack = if (dark) Color(0xFF616669) else Color(0xFFC4C4C4),
    sliderThumb = if (dark) Color(0xFF4C87C8) else Color(0xFF2285E1),
    sliderThumbBorder = Color.Transparent,
    tableHeaderBackground = tableHeader,
    tableHeaderForeground = foreground,
    tableHeaderBorder = border,
    tableGrid = if (dark) Color(0xFF4A4D4F) else Color(0xFFE0E0E0),
    alternateRowBackground = alternateRow,
    treeLine = if (dark) Color(0xFF65686A) else Color(0xFFB8B8B8),
    icon = if (dark) Color(0xFFBEBEBE) else Color(0xFF5A5A5A),
    link = accent,
    accent = accent,
    titleBarBackground = titleBar,
    titleBarForeground = titleBarForeground,
    titleBarInactiveBackground = titleBar,
    titleBarInactiveForeground = if (dark) Color(0xFF9A9D9F) else Color(0xFF7A7A7A),
    windowBorder = border,
    desktopBackground = if (dark) Color(0xFF2E3032) else Color(0xFFE6EBF0),
    error = if (dark) Color(0xFFE5534B) else Color(0xFFE53E4D),
    warning = Color(0xFFE2A53A),
    success = if (dark) Color(0xFF14DC92) else Color(0xFF14A46E),
    info = accent,
)
