package cn.enaium.swing.flatlaf.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import cn.enaium.swing.components.SwingTabLayoutPolicy
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JComboBox
import cn.enaium.swing.components.JFileChooser
import cn.enaium.swing.components.JFileChooserMode
import cn.enaium.swing.components.JMenuBar
import cn.enaium.swing.components.JMenuItemModel
import cn.enaium.swing.components.JMenuModel
import cn.enaium.swing.components.JOptionPane
import cn.enaium.swing.components.JOptionPaneMessageType
import cn.enaium.swing.components.JOptionPaneOptionType
import cn.enaium.swing.components.JSeparator
import cn.enaium.swing.components.JTab
import cn.enaium.swing.components.JTabbedPane
import cn.enaium.swing.components.JToolBar
import cn.enaium.swing.components.JToolBarSeparator
import cn.enaium.swing.components.JDialog
import cn.enaium.swing.flatlaf.FlatLaf
import cn.enaium.swing.flatlaf.FlatLafThemeInfo
import cn.enaium.swing.flatlaf.sample.demo.BasicComponentsPanel
import cn.enaium.swing.flatlaf.sample.demo.DataComponentsPanel
import cn.enaium.swing.flatlaf.sample.demo.DemoHint
import cn.enaium.swing.flatlaf.sample.demo.ExtrasDemoPanel
import cn.enaium.swing.flatlaf.sample.demo.MoreComponentsPanel
import cn.enaium.swing.flatlaf.sample.demo.NewDemoDialog
import cn.enaium.swing.flatlaf.sample.demo.OptionPaneDemoPanel
import cn.enaium.swing.flatlaf.sample.demo.TabsComponentsPanel
import cn.enaium.swing.flatlaf.sample.demo.ThemesPanel
import cn.enaium.swing.flatlaf.sample.demo.demoFlatLafFileSystem
import cn.enaium.swing.theme.LocalSwingLookAndFeel
import cn.enaium.swing.theme.SwingTheme

private data class DemoMessage(
    val title: String,
    val message: String,
    val messageType: JOptionPaneMessageType = JOptionPaneMessageType.Information,
    val optionType: JOptionPaneOptionType = JOptionPaneOptionType.Ok,
    val input: Boolean = false,
)

/**
 * Complete FlatLaf demo.
 *
 * Mirrors the panels, control bar and themes sidebar of the upstream
 * FlatLaf Java demo while rendering through Swing KMP components.
 */
@Composable
fun App(onClose: () -> Unit = {}) {
    var theme by remember { mutableStateOf(FlatLaf.catalog.first()) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var rightToLeft by remember { mutableStateOf(false) }
    var enabled by remember { mutableStateOf(true) }
    var showToolbar by remember { mutableStateOf(true) }
    var showThemes by remember { mutableStateOf(true) }
    var fontScale by remember { mutableStateOf(1f) }
    var message by remember { mutableStateOf<DemoMessage?>(null) }
    var newDialog by remember { mutableStateOf(false) }
    var chooserMode by remember { mutableStateOf<JFileChooserMode?>(null) }
    val fileSystem = remember { demoFlatLafFileSystem() }
    val themes = remember { FlatLaf.catalog }

    fun info(text: String, title: String = "FlatLaf Demo") {
        message = DemoMessage(title = title, message = text)
    }

    SwingTheme(theme.lookAndFeel) {
        val look = LocalSwingLookAndFeel.current
        val density = LocalDensity.current
        CompositionLocalProvider(
            LocalLayoutDirection provides if (rightToLeft) LayoutDirection.Rtl else LayoutDirection.Ltr,
            LocalDensity provides Density(density.density, density.fontScale * fontScale),
        ) {
            val menus = buildMenus(
                theme = theme,
                themes = themes,
                rightToLeft = rightToLeft,
                enabled = enabled,
                showToolbar = showToolbar,
                showThemes = showThemes,
                onTheme = { theme = it },
                onRightToLeft = { rightToLeft = it },
                onEnabled = { enabled = it },
                onShowToolbar = { showToolbar = it },
                onShowThemes = { showThemes = it },
                onNew = { newDialog = true },
                onOpen = { chooserMode = JFileChooserMode.Open },
                onSaveAs = { chooserMode = JFileChooserMode.Save },
                onClose = onClose,
                onMessage = { text, title -> info(text, title) },
                onZoom = { delta ->
                    fontScale = (fontScale + delta).coerceIn(0.75f, 2f)
                },
                onResetZoom = { fontScale = 1f },
            )

            Column(Modifier.fillMaxSize().background(look.colors.background)) {
                JMenuBar(menus)
                if (showToolbar) {
                    DemoToolbar(
                        onMessage = { info(it, "Toolbar") },
                    )
                }
                Row(Modifier.weight(1f).fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                    ) {
                        JTabbedPane(
                            tabs = demoTabs(theme),
                            selectedIndex = selectedTab,
                            onSelectedIndexChange = { selectedTab = it },
                            modifier = Modifier.fillMaxSize(),
                            tabLayoutPolicy = SwingTabLayoutPolicy.Scroll,
                        )
                        if (!enabled) {
                            Box(
                                Modifier
                                    .fillMaxSize()
                                    .pointerInput(Unit) {
                                        awaitPointerEventScope {
                                            while (true) {
                                                val event = awaitPointerEvent(PointerEventPass.Initial)
                                                event.changes.forEach { it.consume() }
                                            }
                                        }
                                    },
                            )
                        }
                    }
                    if (showThemes) {
                        Box(
                            Modifier
                                .width(1.dp)
                                .fillMaxHeight()
                                .background(look.colors.border),
                        )
                        ThemesPanel(
                            selected = theme,
                            onSelect = { theme = it },
                            modifier = Modifier
                                .width(282.dp)
                                .fillMaxHeight(),
                        )
                    }
                }
                ControlBar(
                    themes = themes,
                    theme = theme,
                    rightToLeft = rightToLeft,
                    enabled = enabled,
                    onTheme = { theme = it },
                    onRightToLeft = { rightToLeft = it },
                    onEnabled = { enabled = it },
                    onClose = onClose,
                )
            }

            message?.let { current ->
                JOptionPane(
                    visible = true,
                    message = current.message,
                    onResult = { _, _ -> message = null },
                    title = current.title,
                    messageType = current.messageType,
                    optionType = current.optionType,
                    input = current.input,
                )
            }

            JDialog(
                visible = newDialog,
                onDismissRequest = { newDialog = false },
                title = "New",
                width = 460.dp,
            ) {
                NewDemoDialog(
                    onOk = { newDialog = false },
                    onCancel = { newDialog = false },
                )
            }

            JFileChooser(
                visible = chooserMode != null,
                fileSystem = fileSystem,
                onDismissRequest = { chooserMode = null },
                onApprove = { entries ->
                    val mode = chooserMode
                    chooserMode = null
                    val paths = entries.joinToString("\n") { it.path }
                    info(
                        when (mode) {
                            JFileChooserMode.Save -> "Saved to:\n$paths"
                            JFileChooserMode.SelectDirectory -> "Selected directory:\n$paths"
                            else -> "Opened:\n$paths"
                        },
                        if (mode == JFileChooserMode.Save) "Save As" else "Open",
                    )
                },
                title = when (chooserMode) {
                    JFileChooserMode.Save -> "Save As"
                    JFileChooserMode.SelectDirectory -> "Select Directory"
                    else -> "Open"
                },
                mode = chooserMode ?: JFileChooserMode.Open,
                multiSelection = chooserMode == JFileChooserMode.Open,
            )
        }
    }
}

@Composable
private fun ControlBar(
    themes: List<FlatLafThemeInfo>,
    theme: FlatLafThemeInfo,
    rightToLeft: Boolean,
    enabled: Boolean,
    onTheme: (FlatLafThemeInfo) -> Unit,
    onRightToLeft: (Boolean) -> Unit,
    onEnabled: (Boolean) -> Unit,
    onClose: () -> Unit,
) {
    val look = LocalSwingLookAndFeel.current
    val index = themes.indexOfFirst { it.id == theme.id }.coerceAtLeast(0)
    JSeparator()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        JComboBox(
            items = themes.map {
                if (it.category == "Core Themes") it.name else "${it.category} / ${it.name}"
            },
            selectedIndex = index,
            onSelectedIndexChange = { selected ->
                themes.getOrNull(selected)?.let(onTheme)
            },
            modifier = Modifier.width(290.dp),
        )
        Spacer(Modifier.width(10.dp))
        JCheckBox("right-to-left", rightToLeft, onRightToLeft)
        Spacer(Modifier.width(8.dp))
        JCheckBox("enabled", enabled, onEnabled)
        Spacer(Modifier.weight(1f))
        DemoHint(
            "${theme.name} · ${themes.size} themes · Compose ${if (look.dark) "dark" else "light"}",
            Modifier.padding(end = 12.dp),
        )
        JButton("Close", onClose, isDefault = true, minWidth = 72.dp)
    }
}

private fun buildMenus(
    theme: FlatLafThemeInfo,
    themes: List<FlatLafThemeInfo>,
    rightToLeft: Boolean,
    enabled: Boolean,
    showToolbar: Boolean,
    showThemes: Boolean,
    onTheme: (FlatLafThemeInfo) -> Unit,
    onRightToLeft: (Boolean) -> Unit,
    onEnabled: (Boolean) -> Unit,
    onShowToolbar: (Boolean) -> Unit,
    onShowThemes: (Boolean) -> Unit,
    onNew: () -> Unit,
    onOpen: () -> Unit,
    onSaveAs: () -> Unit,
    onClose: () -> Unit,
    onMessage: (String, String) -> Unit,
    onZoom: (Float) -> Unit,
    onResetZoom: () -> Unit,
): List<JMenuModel> {
    fun action(
        text: String,
        accelerator: String? = null,
        click: () -> Unit,
    ) = JMenuItemModel.Action(text = text, onClick = click, accelerator = accelerator)

    fun check(
        text: String,
        selected: Boolean,
        click: () -> Unit,
    ) = JMenuItemModel.CheckBox(text = text, checked = selected, onClick = click)

    val themeItems = themes
        .filter { it.category == "Core Themes" }
        .map { item ->
            JMenuItemModel.Radio(
                text = item.name,
                checked = item.id == theme.id,
                onClick = { onTheme(item) },
            )
        }

    return listOf(
        JMenuModel(
            title = "File",
            items = listOf(
                action("New", "Ctrl+N", onNew),
                action("Open...", "Ctrl+O", onOpen),
                action("Save As...", "Ctrl+S", onSaveAs),
                JMenuItemModel.Separator,
                action("Open (System)...") { onMessage("System file chooser is not available in the KMP demo.", "Open") },
                action("Save As (System)...") { onMessage("System file chooser is not available in the KMP demo.", "Save As") },
                JMenuItemModel.Separator,
                action("Clone Window") { onMessage("Multiple windows are host-controlled in Compose KMP.", "FlatLaf Demo") },
                action("Close Window") { onClose() },
                action("Exit") { onClose() },
            ),
        ),
        JMenuModel(
            title = "Edit",
            items = listOf(
                action("Undo", "Ctrl+Z") { onMessage("Undo is provided by the host editor.", "Edit") },
                action("Redo", "Ctrl+Y") { onMessage("Redo is provided by the host editor.", "Edit") },
                JMenuItemModel.Separator,
                action("Cut", "Ctrl+X") { onMessage("Use the platform clipboard to cut text.", "Edit") },
                action("Copy", "Ctrl+C") { onMessage("Use the platform clipboard to copy text.", "Edit") },
                action("Paste", "Ctrl+V") { onMessage("Use the platform clipboard to paste text.", "Edit") },
                action("Delete", "Del") { onMessage("Delete is provided by the focused editor.", "Edit") },
            ),
        ),
        JMenuModel(
            title = "View",
            items = listOf(
                check("Show toolbar", showToolbar) { onShowToolbar(!showToolbar) },
                check("Show themes panel", showThemes) { onShowThemes(!showThemes) },
                JMenuItemModel.Separator,
                JMenuItemModel.SubMenu(
                    text = "Show View",
                    items = listOf(
                        action("Error Log") { onMessage("Error Log view selected.", "View") },
                        action("Search") { onMessage("Search view selected.", "View") },
                        JMenuItemModel.SubMenu(
                            text = "More Views",
                            items = listOf(
                                action("Project") { onMessage("Project view selected.", "View") },
                                action("Structure") { onMessage("Structure view selected.", "View") },
                                action("Properties") { onMessage("Properties view selected.", "View") },
                            ),
                        ),
                    ),
                ),
                JMenuItemModel.SubMenu(
                    text = "Scrolling Menu",
                    items = (1..40).map { action("Item $it") { onMessage("Selected menu item $it.", "Menu Item") } },
                ),
                action("HTML Menu Item") { onMessage("<html><b>HTML</b> menu items are supported.</html>", "Menu Item") },
            ),
        ),
        JMenuModel(
            title = "Zoom",
            items = listOf(
                action("Reset Zoom") { onResetZoom() },
                action("Increase Zoom", "Ctrl++") { onZoom(0.1f) },
                action("Decrease Zoom", "Ctrl+-") { onZoom(-0.1f) },
            ),
        ),
        JMenuModel(
            title = "Font",
            items = listOf(
                action("Restore Font") { onResetZoom() },
                action("Increase Font", "Ctrl+Shift++") { onZoom(0.1f) },
                action("Decrease Font", "Ctrl+Shift+-") { onZoom(-0.1f) },
                JMenuItemModel.Separator,
                action("Default Font") { onResetZoom() },
            ),
        ),
        JMenuModel(
            title = "Options",
            items = listOf(
                check("Right-to-left", rightToLeft) { onRightToLeft(!rightToLeft) },
                check("Enabled", enabled) { onEnabled(!enabled) },
                JMenuItemModel.Separator,
                check("Show toolbar", showToolbar) { onShowToolbar(!showToolbar) },
                check("Show themes panel", showThemes) { onShowThemes(!showThemes) },
                JMenuItemModel.Separator,
                JMenuItemModel.SubMenu("Core Theme", themeItems),
            ),
        ),
        JMenuModel(
            title = "Help",
            items = listOf(
                action("About") {
                    onMessage(
                        "FlatLaf Demo for Swing KMP\n\n" +
                            "Demonstrates ${FlatLaf.catalog.size} FlatLaf themes and the " +
                            "complete FlatLaf demo component set.",
                        "About",
                    )
                },
                action("Preferences") {
                    onMessage(
                        "FlatLaf Demo for Swing KMP does not have application preferences.\n" +
                            "This dialog demonstrates the FlatLaf dialog surface.",
                        "Preferences",
                    )
                },
                action("Show Hints") { onMessage("Use the Themes panel to try all bundled themes.", "Hints") },
            ),
        ),
    )
}

@Composable
private fun DemoToolbar(onMessage: (String) -> Unit) {
    JToolBar {
        JButton("◀", { onMessage("Back") }, minWidth = 30.dp, toolTipText = "Back")
        JButton("▶", { onMessage("Forward") }, minWidth = 30.dp, toolTipText = "Forward")
        JToolBarSeparator()
        JButton("✂", { onMessage("Cut") }, minWidth = 30.dp, toolTipText = "Cut")
        JButton("⧉", { onMessage("Copy") }, minWidth = 30.dp, toolTipText = "Copy")
        JButton("📋", { onMessage("Paste") }, minWidth = 30.dp, toolTipText = "Paste")
        JToolBarSeparator()
        JButton("⟳", { onMessage("Refresh") }, minWidth = 30.dp, toolTipText = "Refresh")
        JButton("☑", { onMessage("Show details") }, minWidth = 30.dp, toolTipText = "Show Details")
    }
}

@Composable
private fun demoTabs(theme: FlatLafThemeInfo): List<JTab> = listOf(
    JTab("Basic Components", content = { BasicComponentsPanel() }),
    JTab("More Components", content = { MoreComponentsPanel() }),
    JTab("Data Components", content = { DataComponentsPanel() }),
    JTab("Tabs", content = { TabsComponentsPanel() }),
    JTab("Option Pane", content = { OptionPaneDemoPanel() }),
    JTab("Extras", content = { ExtrasDemoPanel() }),
)
