package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.SwingSelectionMode
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JList
import cn.enaium.swing.components.JScrollPane
import cn.enaium.swing.components.JTable
import cn.enaium.swing.components.JTableColumn
import cn.enaium.swing.components.JTree
import cn.enaium.swing.components.JTreeNode
import cn.enaium.swing.theme.LocalSwingLookAndFeel

/**
 * The "Data Components" tab from the FlatLaf demo: lists, trees and a table
 * with the same selection variants and option switches as upstream.
 */
@Composable
fun DataComponentsPanel() {
    val look = LocalSwingLookAndFeel.current
    val items = remember { (1..15).map { "item $it" } }
    val root = remember { demoTrees() }
    val colors = root.children[0]

    var listSquare by remember { mutableStateOf(setOf(1, 4, 5)) }
    var listRounded by remember { mutableStateOf(setOf(1, 4, 5)) }
    val initialTreeSelection = remember { setOf(colors, colors.children[2], colors.children[3]) }
    var treeSquare by remember { mutableStateOf(initialTreeSelection) }
    var treeRounded by remember { mutableStateOf(initialTreeSelection) }
    val initialExpansion = remember { setOf(root, colors) }
    var expandedSquare by remember { mutableStateOf(initialExpansion) }
    var expandedRounded by remember { mutableStateOf(initialExpansion) }
    var listAlternating by remember { mutableStateOf(false) }
    var treeWideSelection by remember { mutableStateOf(true) }
    var treeAlternating by remember { mutableStateOf(false) }
    var roundedSelection by remember { mutableStateOf(false) }
    var showHorizontalLines by remember(look) { mutableStateOf(look.style.tableShowHorizontalLines) }
    var showVerticalLines by remember(look) { mutableStateOf(look.style.tableShowVerticalLines) }
    var intercellSpacing by remember { mutableStateOf(false) }
    var redGridColor by remember { mutableStateOf(false) }
    var rowSelection by remember { mutableStateOf(true) }
    var columnSelection by remember { mutableStateOf(false) }
    var tableAlternating by remember { mutableStateOf(false) }
    var dragAndDrop by remember { mutableStateOf(false) }
    var tableRow by remember { mutableStateOf<Int?>(1) }
    var tableColumn by remember { mutableStateOf<Int?>(null) }

    DemoPage {
        DemoHeading("Data Components")
        DemoHint("Lists, trees and tables with the FlatLaf selection and stripe variants.")

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(Modifier.width(58.dp))
            JLabel("Square Selection", modifier = Modifier.width(170.dp), fontSize = 11.sp)
            JLabel("Rounded Selection", modifier = Modifier.width(170.dp), fontSize = 11.sp)
            JLabel("Disabled", modifier = Modifier.width(170.dp), fontSize = 11.sp)
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(Modifier.width(58.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                JLabel("JList:", fontWeight = FontWeight.Bold)
            }
            JScrollPane(
                modifier = Modifier.width(170.dp).height(150.dp),
                border = null,
            ) {
                JList(
                    items = items,
                    selectedIndices = listSquare,
                    onSelectionChange = { listSquare = it },
                    selectionMode = SwingSelectionMode.MultipleInterval,
                    alternatingRows = listAlternating,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            JScrollPane(
                modifier = Modifier.width(170.dp).height(150.dp),
                border = null,
            ) {
                JList(
                    items = items,
                    selectedIndices = listRounded,
                    onSelectionChange = { listRounded = it },
                    selectionMode = SwingSelectionMode.MultipleInterval,
                    alternatingRows = listAlternating,
                    selectionCornerRadius = 3.dp,
                    selectionHorizontalInset = 1.dp,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            Box(Modifier.width(170.dp).height(150.dp).alpha(0.55f)) {
                JScrollPane(
                    modifier = Modifier.fillMaxSize(),
                    border = null,
                ) {
                    JList(
                        items = items,
                        selectedIndices = emptySet(),
                        onSelectionChange = {},
                        selectionMode = SwingSelectionMode.MultipleInterval,
                        enabled = false,
                        alternatingRows = listAlternating,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
            Column(Modifier.width(150.dp)) {
                JCheckBox("alternating rows", listAlternating, { listAlternating = it })
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            JLabel("JTree:", modifier = Modifier.width(58.dp), fontWeight = FontWeight.Bold)
            JScrollPane(Modifier.width(170.dp).height(170.dp), border = null) {
                JTree(
                    root = root,
                    selectedNodes = treeSquare,
                    onSelectedNodesChange = { treeSquare = it },
                    expandedNodes = expandedSquare,
                    onExpandedChange = { expandedSquare = it },
                    alternatingRows = treeAlternating,
                    wideSelection = treeWideSelection,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            JScrollPane(Modifier.width(170.dp).height(170.dp), border = null) {
                JTree(
                    root = root,
                    selectedNodes = treeRounded,
                    onSelectedNodesChange = { treeRounded = it },
                    expandedNodes = expandedRounded,
                    onExpandedChange = { expandedRounded = it },
                    alternatingRows = treeAlternating,
                    wideSelection = treeWideSelection,
                    selectionCornerRadius = 3.dp,
                    selectionHorizontalInset = 1.dp,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            Box(Modifier.width(170.dp).height(170.dp).alpha(0.55f)) {
                JScrollPane(Modifier.fillMaxSize(), border = null) {
                    JTree(
                        root = root,
                        expandedNodes = initialExpansion,
                        enabled = false,
                        alternatingRows = treeAlternating,
                        wideSelection = treeWideSelection,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
            Column(Modifier.width(150.dp)) {
                JCheckBox("wide selection", treeWideSelection, { treeWideSelection = it })
                JCheckBox("alternating rows", treeAlternating, { treeAlternating = it })
            }
        }

        DemoDivider()
        DemoSection(
            title = "JTable",
            hint = "Selection, grid lines, alternating rows and editable cells.",
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                val tableModifier = Modifier
                    .weight(1f)
                    .height(260.dp)
                JScrollPane(modifier = tableModifier, border = null) {
                    JTable(
                        columns = listOf(
                            JTableColumn("Not editable", 110.dp),
                            JTableColumn("Text", 90.dp),
                            JTableColumn("Combo", 100.dp),
                            JTableColumn("Combo Editable", 120.dp),
                            JTableColumn("Integer", 80.dp),
                            JTableColumn("Boolean", 80.dp),
                        ),
                        rows = tableRows,
                        selectedRow = tableRow,
                        onSelectedRowChange = { tableRow = it },
                        selectedColumn = tableColumn,
                        onSelectedColumnChange = { tableColumn = it },
                        rowSelectionAllowed = rowSelection,
                        columnSelectionAllowed = columnSelection,
                        showHorizontalLines = showHorizontalLines,
                        showVerticalLines = showVerticalLines,
                        gridColor = if (redGridColor) Color.Red else look.colors.tableGrid,
                        intercellSpacing = if (intercellSpacing) DpSize(1.dp, 1.dp) else DpSize.Zero,
                        selectionCornerRadius = if (roundedSelection) 3.dp else 0.dp,
                        selectionHorizontalInset = if (roundedSelection && rowSelection) 1.dp else 0.dp,
                        alternatingRows = tableAlternating,
                        editableCells = true,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                Column(Modifier.width(190.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    JCheckBox("rounded selection", roundedSelection, { roundedSelection = it })
                    JCheckBox("show horizontal lines", showHorizontalLines, { showHorizontalLines = it })
                    JCheckBox("show vertical lines", showVerticalLines, { showVerticalLines = it })
                    JCheckBox("intercell spacing", intercellSpacing, { intercellSpacing = it })
                    JCheckBox("red grid color", redGridColor, { redGridColor = it })
                    JCheckBox("row selection", rowSelection, { rowSelection = it })
                    JCheckBox("column selection", columnSelection, { columnSelection = it })
                    JCheckBox("alternating rows", tableAlternating, { tableAlternating = it })
                    JCheckBox("enable drag and drop", dragAndDrop, { dragAndDrop = it })
                }
            }
        }
    }
}

private val tableRows: List<List<String>> = listOf(
    listOf("item 1", "item 1b", "January", "July", "123", ""),
    listOf("item 2", "item 2b", "February", "August", "456", "true"),
    listOf("item 3", "", "March", "", "", ""),
    listOf("item 4", "", "April", "", "", ""),
    listOf("item 5", "", "May", "", "", ""),
    listOf("item 6", "", "June", "", "", ""),
    listOf("item 7", "", "July", "", "", ""),
    listOf("item 8", "", "August", "", "", ""),
    listOf("item 9", "", "September", "", "", ""),
    listOf("item 10", "", "October", "", "", ""),
    listOf("item 11", "", "November", "", "", ""),
    listOf("item 12", "", "December", "", "", ""),
)

private fun demoTrees(): JTreeNode {
    val colors = JTreeNode(
        label = "colors",
        children = listOf(
            JTreeNode("blue"),
            JTreeNode("violet"),
            JTreeNode("red"),
            JTreeNode("yellow"),
        ),
    )
    val sports = JTreeNode(
        label = "sports",
        children = listOf(
            JTreeNode("basketball"),
            JTreeNode("soccer"),
            JTreeNode("football"),
            JTreeNode("hockey"),
        ),
    )
    val food = JTreeNode(
        label = "food",
        children = listOf(
            JTreeNode("hot dogs"),
            JTreeNode(
                label = "pizza",
                children = listOf(
                    JTreeNode("pizza aglio e olio"),
                    JTreeNode("pizza margherita bianca"),
                ),
            ),
            JTreeNode("ravioli"),
            JTreeNode("bananas"),
        ),
    )
    return JTreeNode("JTree", listOf(colors, sports, food))
}
