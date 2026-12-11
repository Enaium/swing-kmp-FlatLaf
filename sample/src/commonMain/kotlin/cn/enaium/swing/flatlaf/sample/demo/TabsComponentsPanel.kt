package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.components.SwingTabLayoutPolicy
import cn.enaium.swing.components.SwingTabPlacement
import cn.enaium.swing.components.SwingTabRotation
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JComboBox
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JMenuItemModel
import cn.enaium.swing.components.JOptionPane
import cn.enaium.swing.components.JOptionPaneMessageType
import cn.enaium.swing.components.JPopupMenu
import cn.enaium.swing.components.JTab
import cn.enaium.swing.components.JTabbedPane
import cn.enaium.swing.components.JToggleButton
import cn.enaium.swing.components.JToolBar
import cn.enaium.swing.components.JToolBarSeparator
import cn.enaium.swing.theme.LocalSwingLookAndFeel
import kotlinx.coroutines.launch

private val tabIcons = listOf("⌕", "◷", "★", "⚙", "▤", "◈", "✎", "❖", "⌂")

/**
 * The "Tabs" tab from the FlatLaf demo.
 *
 * Core JTabbedPane covers placement, layout and closable tabs; the sample tab
 * strip demonstrates icon placement, area alignment, width modes, title
 * alignment, card/underline type and tab separators.
 */
@Composable
fun TabsComponentsPanel() {
    val look = LocalSwingLookAndFeel.current
    var placement by remember { mutableIntStateOf(0) }
    var layoutPolicy by remember { mutableIntStateOf(0) }
    var extraTabs by remember { mutableStateOf(false) }
    var closableTabs by remember {
        mutableStateOf(
            listOf(
                "Tab 1" to "tab content 1",
                "Second Tab" to "tab content 2",
                "3rd Tab" to "tab content 3",
            ),
        )
    }
    var closableSelected by remember { mutableIntStateOf(0) }
    var leadingComponent by remember { mutableStateOf(true) }
    var trailingComponent by remember { mutableStateOf(true) }
    var iconPlacement by remember { mutableIntStateOf(0) }
    var areaAlignment by remember { mutableIntStateOf(0) }
    var widthMode by remember { mutableIntStateOf(0) }
    var titleAlignment by remember { mutableIntStateOf(1) }
    var minWidth by remember { mutableStateOf(false) }
    var maxWidth by remember { mutableStateOf(false) }
    var cardTabs by remember { mutableStateOf(false) }
    var showSeparators by remember { mutableStateOf(false) }
    var stripSelected by remember { mutableIntStateOf(0) }
    var dialog by remember { mutableStateOf<String?>(null) }
    var scrollButtons by remember { mutableStateOf(true) }
    var tabsPopup by remember { mutableStateOf(true) }
    var trailingOnly by remember { mutableStateOf(false) }
    var tabRotation by remember { mutableStateOf(SwingTabRotation.None) }
    var policySelected by remember { mutableIntStateOf(0) }

    DemoPage {
        DemoHeading("Tabs")
        DemoHint("FlatLaf tab placement, layout, close actions, icons, alignment, widths and card/underline modes.")

        DemoSection(
            title = "Tab placement",
            hint = "Switch the tab area between top, bottom, left and right.",
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("top", "bottom", "left", "right"),
                    selectedIndex = placement,
                    onSelectedIndexChange = { placement = it },
                    modifier = Modifier.width(140.dp),
                )
                JCheckBox("scroll layout", layoutPolicy == 1, { layoutPolicy = if (it) 1 else 0 })
                JCheckBox("extra tabs", extraTabs, { extraTabs = it })
            }
            val placementValue = when (placement) {
                1 -> SwingTabPlacement.Bottom
                2 -> SwingTabPlacement.Left
                3 -> SwingTabPlacement.Right
                else -> SwingTabPlacement.Top
            }
            val base = listOf(
                JTab("Tab 1", content = { TabContent("tab content 1") }),
                JTab("Second Tab", content = { TabContent("tab content 2") }),
                JTab("Disabled", enabled = false, content = { TabContent("tab content 3") }),
            )
            val tabs = if (extraTabs) {
                base + (4..10).map { index ->
                    JTab("Tab $index", content = { TabContent("tab content $index") })
                }
            } else {
                base
            }
            var selected by remember { mutableIntStateOf(0) }
            JTabbedPane(
                tabs = tabs,
                selectedIndex = selected.coerceIn(0, tabs.lastIndex),
                onSelectedIndexChange = { selected = it },
                modifier = Modifier.width(760.dp).height(190.dp),
                tabPlacement = placementValue,
                tabLayoutPolicy = if (layoutPolicy == 1) SwingTabLayoutPolicy.Scroll else SwingTabLayoutPolicy.Wrap,
            )
        }

        DemoSection(
            title = "Tab layout",
            hint = "Scroll layout adds arrow-scrollable tabs; wrap layout uses multiple tab rows.",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("scroll", "wrap"),
                    selectedIndex = layoutPolicy,
                    onSelectedIndexChange = { layoutPolicy = it },
                    modifier = Modifier.width(140.dp),
                )
            }
            var selected by remember { mutableIntStateOf(0) }
            JTabbedPane(
                tabs = (1..9).map { index ->
                    JTab(if (index == 2) "Second Tab" else "Tab $index", content = { TabContent("content $index") })
                },
                selectedIndex = selected,
                onSelectedIndexChange = { selected = it },
                modifier = Modifier.width(760.dp).height(120.dp),
                tabLayoutPolicy = if (layoutPolicy == 1) SwingTabLayoutPolicy.Scroll else SwingTabLayoutPolicy.Wrap,
            )
        }

        DemoSection(
            title = "Closable tabs",
            hint = "The close glyph is part of the tab strip; closing updates the hoisted tab list.",
        ) {
            JTabbedPane(
                tabs = closableTabs.map { (title, content) ->
                    JTab(title, content = { TabContent(content) })
                },
                selectedIndex = closableSelected.coerceIn(0, closableTabs.lastIndex.coerceAtLeast(0)),
                onSelectedIndexChange = { closableSelected = it },
                modifier = Modifier.width(760.dp).height(120.dp),
                closable = closableTabs.isNotEmpty(),
                onTabClose = { index ->
                    val title = closableTabs.getOrNull(index)?.first
                    closableTabs = closableTabs.filterIndexed { i, _ -> i != index }
                    closableSelected = closableSelected.coerceAtMost((closableTabs.size - 1).coerceAtLeast(0))
                    dialog = "Closed tab '$title'."
                },
            )
            if (closableTabs.isEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DemoHint("All tabs were closed.")
                    JButton("Reset tabs", {
                        closableTabs = listOf(
                            "Tab 1" to "tab content 1",
                            "Second Tab" to "tab content 2",
                            "3rd Tab" to "tab content 3",
                        )
                    })
                }
            }
        }

        DemoSection(
            title = "Custom tab area components",
            hint = "Leading and trailing tab-area controls surround the tab strip in this KMP renderer.",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                JToggleButton("leading", leadingComponent, { leadingComponent = it })
                JToggleButton("trailing", trailingComponent, { trailingComponent = it })
            }
            Column(Modifier.width(760.dp)) {
                if (leadingComponent) {
                    JToolBar(Modifier.fillMaxWidth()) {
                        JButton("▣", {}, minWidth = 26.dp)
                        JButton("▤", {}, minWidth = 26.dp)
                        JToolBarSeparator()
                        JLabel("leading tab-area component", fontSize = 11.sp)
                    }
                }
                var selected by remember { mutableIntStateOf(0) }
                JTabbedPane(
                    tabs = listOf(
                        JTab("Tab 1", content = { TabContent("tab content 1") }),
                        JTab("Second Tab", content = { TabContent("tab content 2") }),
                    ),
                    selectedIndex = selected,
                    onSelectedIndexChange = { selected = it },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                )
                if (trailingComponent) {
                    JToolBar(Modifier.fillMaxWidth()) {
                        JButton("⧉", {}, minWidth = 26.dp)
                        JButton("◈", {}, minWidth = 26.dp)
                        JButton("▤", {}, minWidth = 26.dp)
                    }
                }
            }
        }

        DemoSection(
            title = "Tab icon placement",
            hint = "top / bottom / leading / trailing",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("top", "bottom", "leading", "trailing"),
                    selectedIndex = iconPlacement,
                    onSelectedIndexChange = { iconPlacement = it },
                    modifier = Modifier.width(150.dp),
                )
            }
            DemoTabStrip(
                tabs = listOf("Search", "Recents", "Favorites", "Settings"),
                icons = tabIcons,
                selectedIndex = stripSelected,
                onSelectedIndexChange = { stripSelected = it },
                modifier = Modifier.width(760.dp),
                iconPlacement = when (iconPlacement) {
                    1 -> DemoTabIconPlacement.Bottom
                    2 -> DemoTabIconPlacement.Leading
                    3 -> DemoTabIconPlacement.Trailing
                    else -> DemoTabIconPlacement.Top
                },
                card = cardTabs,
                separators = showSeparators,
            )
        }

        DemoSection(
            title = "Tab area alignment",
            hint = "leading / center / trailing / fill",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("leading", "center", "trailing", "fill"),
                    selectedIndex = areaAlignment,
                    onSelectedIndexChange = { areaAlignment = it },
                    modifier = Modifier.width(150.dp),
                )
            }
            DemoTabStrip(
                tabs = listOf("Search", "Recents", "Favorites"),
                icons = tabIcons,
                selectedIndex = stripSelected.coerceAtMost(2),
                onSelectedIndexChange = { stripSelected = it },
                modifier = Modifier.width(760.dp),
                areaAlignment = when (areaAlignment) {
                    1 -> DemoTabAreaAlignment.Center
                    2 -> DemoTabAreaAlignment.Trailing
                    3 -> DemoTabAreaAlignment.Fill
                    else -> DemoTabAreaAlignment.Leading
                },
                card = cardTabs,
                separators = showSeparators,
            )
        }

        DemoSection(
            title = "Tab width mode",
            hint = "preferred / equal / compact / iconOnly",
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("preferred", "equal", "compact", "iconOnly"),
                    selectedIndex = widthMode,
                    onSelectedIndexChange = { widthMode = it },
                    modifier = Modifier.width(150.dp),
                )
                JCheckBox("minimum 80", minWidth, { minWidth = it })
                JCheckBox("maximum 80", maxWidth, { maxWidth = it })
            }
            DemoTabStrip(
                tabs = listOf("Short", "Longer Title", "Favorites"),
                icons = tabIcons,
                selectedIndex = stripSelected.coerceAtMost(2),
                onSelectedIndexChange = { stripSelected = it },
                modifier = Modifier.width(760.dp),
                widthMode = when (widthMode) {
                    1 -> DemoTabWidthMode.Equal
                    2 -> DemoTabWidthMode.Compact
                    3 -> DemoTabWidthMode.IconOnly
                    else -> DemoTabWidthMode.Preferred
                },
                minTabWidth = if (minWidth) 80.dp else null,
                maxTabWidth = if (maxWidth) 80.dp else null,
                card = cardTabs,
                separators = showSeparators,
            )
        }

        DemoSection(
            title = "Tab title alignment",
            hint = "leading / center / trailing",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("leading", "center", "trailing"),
                    selectedIndex = titleAlignment,
                    onSelectedIndexChange = { titleAlignment = it },
                    modifier = Modifier.width(150.dp),
                )
            }
            DemoTabStrip(
                tabs = listOf("A", "Very long title", "C"),
                icons = tabIcons,
                selectedIndex = stripSelected.coerceAtMost(2),
                onSelectedIndexChange = { stripSelected = it },
                modifier = Modifier.width(760.dp),
                titleAlignment = when (titleAlignment) {
                    0 -> DemoTabTitleAlignment.Leading
                    2 -> DemoTabTitleAlignment.Trailing
                    else -> DemoTabTitleAlignment.Center
                },
                card = cardTabs,
                separators = showSeparators,
            )
        }

        DemoSection(
            title = "Tab type and separators",
            hint = "Underlined vs. card tab type, with optional tab separators.",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JCheckBox("card tab type", cardTabs, { cardTabs = it })
                JCheckBox("show tab separators", showSeparators, { showSeparators = it })
            }
            DemoTabStrip(
                tabs = listOf("Search", "Recents", "Favorites"),
                icons = tabIcons,
                selectedIndex = stripSelected.coerceAtMost(2),
                onSelectedIndexChange = { stripSelected = it },
                modifier = Modifier.width(760.dp),
                card = cardTabs,
                separators = showSeparators,
            )
        }

        DemoSection(
            title = "Rotation and popup policies",
            hint = "Scroll buttons, tab popup and title rotation are interactive in this strip.",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                JComboBox(
                    items = listOf("scroll buttons: asNeeded", "scroll buttons: never"),
                    selectedIndex = if (scrollButtons) 0 else 1,
                    onSelectedIndexChange = { scrollButtons = it == 0 },
                    modifier = Modifier.width(230.dp),
                )
                JComboBox(
                    items = listOf("popup: asNeeded", "popup: never"),
                    selectedIndex = if (tabsPopup) 0 else 1,
                    onSelectedIndexChange = { tabsPopup = it == 0 },
                    modifier = Modifier.width(170.dp),
                )
                JComboBox(
                    items = listOf("placement: both", "placement: trailing"),
                    selectedIndex = if (trailingOnly) 1 else 0,
                    onSelectedIndexChange = { trailingOnly = it == 1 },
                    modifier = Modifier.width(190.dp),
                )
                JComboBox(
                    items = SwingTabRotation.entries.map { "rotation: ${it.name.lowercase()}" },
                    selectedIndex = tabRotation.ordinal,
                    onSelectedIndexChange = { tabRotation = SwingTabRotation.entries[it] },
                    modifier = Modifier.width(190.dp),
                )
            }
            PolicyTabsDemo(
                scrollButtons = scrollButtons,
                showPopup = tabsPopup,
                trailingOnly = trailingOnly,
                rotation = tabRotation,
                selectedIndex = policySelected,
                onSelectedIndexChange = { policySelected = it },
            )
        }
    }

    dialog?.let { message ->
        JOptionPane(
            visible = true,
            message = message,
            onResult = { _, _ -> dialog = null },
            title = "Tab Closed",
            messageType = JOptionPaneMessageType.Plain,
        )
    }
}

@Composable
private fun PolicyTabsDemo(
    scrollButtons: Boolean,
    showPopup: Boolean,
    trailingOnly: Boolean,
    rotation: SwingTabRotation,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
) {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    val scroll = rememberScrollState()
    val scope = rememberCoroutineScope()
    var popupOpen by remember { mutableStateOf(false) }
    val tabs = remember { (1..18).map { JTab("Tab $it") {} } }
    val rotated = rotation == SwingTabRotation.Left || rotation == SwingTabRotation.Right
    val selected = selectedIndex.coerceIn(0, tabs.lastIndex)

    Column(Modifier.width(760.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            if (scrollButtons && !trailingOnly) {
                JButton(
                    "◀",
                    { scope.launch { scroll.animateScrollTo((scroll.value - 140).coerceAtLeast(0)) } },
                    minWidth = 28.dp,
                    enabled = scroll.value > 0,
                )
            }
            Box(
                modifier = Modifier.weight(1f)
                    .height(if (rotated) 64.dp else look.metrics.tabHeight)
                    .horizontalScroll(scroll),
            ) {
                JTabbedPane(
                    tabs = tabs,
                    selectedIndex = selected,
                    onSelectedIndexChange = onSelectedIndexChange,
                    tabRotation = rotation,
                )
            }
            if (scrollButtons) {
                JButton(
                    "▶",
                    { scope.launch { scroll.animateScrollTo((scroll.value + 140).coerceAtMost(scroll.maxValue)) } },
                    minWidth = 28.dp,
                    enabled = scroll.value < scroll.maxValue,
                )
            }
            if (showPopup) {
                Box {
                    JButton(
                        "▼",
                        { popupOpen = !popupOpen },
                        minWidth = 28.dp,
                        toolTipText = "Show all tabs",
                    )
                    JPopupMenu(
                        entries = tabs.mapIndexed { index, title ->
                            JMenuItemModel.Action(
                                text = title.title,
                                onClick = {
                                    onSelectedIndexChange(index)
                                    popupOpen = false
                                },
                            )
                        },
                        visible = popupOpen,
                        onDismissRequest = { popupOpen = false },
                        offset = IntOffset(0, 28),
                    )
                }
            }
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(70.dp)
                .background(colors.panelBackground),
            contentAlignment = Alignment.Center,
        ) {
            JLabel(
                text = "Tab ${selected + 1} content",
                color = colors.disabledForeground,
                fontSize = 12.sp,
            )
        }
    }
}

@Composable
private fun TabContent(text: String) {
    val look = LocalSwingLookAndFeel.current
    JLabel(
        text = text,
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        color = look.colors.disabledForeground,
        fontSize = 12.sp,
    )
}
