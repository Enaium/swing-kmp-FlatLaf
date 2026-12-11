package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.SwingBorder
import cn.enaium.swing.SwingOrientation
import cn.enaium.swing.SwingScrollBarPolicy
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JEditorContentType
import cn.enaium.swing.components.JEditorPane
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JPanel
import cn.enaium.swing.components.JProgressBar
import cn.enaium.swing.components.JScrollBar
import cn.enaium.swing.components.JScrollPane
import cn.enaium.swing.components.JSeparator
import cn.enaium.swing.components.JSlider
import cn.enaium.swing.components.JSplitPane
import cn.enaium.swing.components.JToggleButton
import cn.enaium.swing.components.JToolBar
import cn.enaium.swing.components.JToolBarSeparator
import cn.enaium.swing.components.JToolTip
import cn.enaium.swing.theme.LocalSwingLookAndFeel

/**
 * The "More Components" tab from the FlatLaf demo: scrollbars, sliders,
 * progress bars, tooltips, toolbars, split panes and rounded flat surfaces.
 */
@Composable
fun MoreComponentsPanel() {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    var progress by remember { mutableIntStateOf(60) }
    var indeterminate by remember { mutableStateOf(false) }
    var vScroll by remember { mutableIntStateOf(30) }
    var hScroll by remember { mutableIntStateOf(30) }
    var slider1 by remember { mutableIntStateOf(30) }
    var slider2 by remember { mutableIntStateOf(30) }
    var split1 by remember { mutableStateOf(0.5f) }
    var split2 by remember { mutableStateOf(0.5f) }
    var split3 by remember { mutableStateOf(0.5f) }

    DemoPage {
        DemoHeading("More Components")
        DemoHint("Scrollbars, separators, sliders, progress bars, tooltips, toolbars, split panes and rounded panels.")

        DemoRow("JScrollPane:") {
            JScrollPane(
                modifier = Modifier.width(90.dp).height(46.dp),
                verticalScrollBarPolicy = SwingScrollBarPolicy.Always,
                horizontalScrollBarPolicy = SwingScrollBarPolicy.Always,
                border = SwingBorder.Line(),
            ) {
                Box(
                    Modifier
                        .width(200.dp)
                        .height(200.dp)
                        .background(colors.fieldBackground),
                )
            }
            Column(Modifier.height(150.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    JScrollBar(vScroll, { vScroll = it }, Modifier.height(120.dp), max = 100)
                    Box(Modifier.height(120.dp)) {
                        JScrollBar(30, {}, Modifier.height(120.dp), max = 100, enabled = false)
                    }
                    JScrollBar(70, {}, Modifier.height(120.dp), max = 100)
                }
                JLabel("vertical", fontSize = 10.sp, color = colors.disabledForeground)
            }
            JSeparator(orientation = SwingOrientation.Vertical, modifier = Modifier.height(120.dp))
            JSlider(
                slider2,
                { slider2 = it },
                modifier = Modifier.height(120.dp),
                orientation = SwingOrientation.Vertical,
                paintTicks = true,
                majorTickSpacing = 50,
                minorTickSpacing = 10,
                paintLabels = true,
            )
            JProgressBar(
                progress,
                modifier = Modifier.width(24.dp).height(120.dp),
                orientation = SwingOrientation.Vertical,
                indeterminate = indeterminate,
            )
            JToolBar(Modifier.height(120.dp), orientation = SwingOrientation.Vertical) {
                JButton("▸", {}, minWidth = 26.dp)
                JButton("▾", {}, minWidth = 26.dp)
                JToolBarSeparator()
                JButton("◇", {}, minWidth = 26.dp)
                JToggleButton("◇", true, {}, minWidth = 26.dp)
            }
            JPanel(
                modifier = Modifier.width(130.dp).height(90.dp),
                border = SwingBorder.Titled("TitledBorder"),
            ) {
                FlowRow(Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    JButton("OK", {}, minWidth = 34.dp)
                    JButton("Cancel", {}, minWidth = 56.dp)
                }
            }
            Column(Modifier.width(200.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                JLabel("HTML:", fontSize = 11.sp)
                JLabel("<html>JLabel HTML<br>Sample <b>content</b><br><u>text</u> with <a href=\"#\">link</a></html>")
                JScrollPane(Modifier.height(70.dp), border = null) {
                    JEditorPane(
                        "<html>JEditorPane HTML<br>Sample <b>content</b><br><u>text</u> with <a href=\"#\">link</a></html>",
                        modifier = Modifier.fillMaxSize(),
                        contentType = JEditorContentType.Html,
                    )
                }
            }
        }

        DemoRow("JScrollBar:") {
            JScrollBar(
                hScroll,
                { hScroll = it },
                modifier = Modifier.width(340.dp),
                max = 100,
                orientation = SwingOrientation.Horizontal,
            )
            JScrollBar(
                30,
                {},
                modifier = Modifier.width(340.dp),
                max = 100,
                orientation = SwingOrientation.Horizontal,
                enabled = false,
            )
        }

        DemoRow("JSeparator:") {
            JSeparator(modifier = Modifier.width(680.dp))
        }

        DemoRow("JSlider:") {
            JSlider(slider1, { slider1 = it }, Modifier.width(320.dp))
            JSlider(30, {}, Modifier.width(320.dp), enabled = false)
        }

        DemoRow("JSlider (ticks/labels):") {
            JSlider(
                progress,
                {
                    progress = it
                },
                Modifier.width(320.dp),
                paintTicks = true,
                majorTickSpacing = 50,
                minorTickSpacing = 10,
                paintLabels = true,
            )
            JSlider(
                30,
                {},
                Modifier.width(320.dp),
                paintTicks = true,
                majorTickSpacing = 50,
                minorTickSpacing = 10,
                paintLabels = true,
                enabled = false,
            )
        }

        DemoRow("JProgressBar:") {
            JProgressBar(progress, Modifier.width(320.dp), indeterminate = indeterminate)
            JProgressBar(progress, Modifier.width(320.dp), stringPainted = true, indeterminate = indeterminate)
            JCheckBox("indeterminate", indeterminate, {
                indeterminate = it
                if (it) progress = 60
            })
        }

        DemoRow("JToolTip:") {
            JToolTip("Some text in tool tip.")
            JToolTip("Tool tip with\nmultiple\nlines.")
        }

        DemoRow("JToolBar:") {
            JToolBar(Modifier.width(690.dp)) {
                JButton("▸", {}, minWidth = 28.dp)
                JButton("▾", {}, minWidth = 28.dp)
                JToolBarSeparator()
                JButton("Text", {}, minWidth = 48.dp)
                JToggleButton("Toggle", true, {}, minWidth = 58.dp)
                JToolBarSeparator()
                JLabel("Button group hover:", fontSize = 11.sp)
                JToggleButton("▣", true, {}, minWidth = 28.dp)
                JToggleButton("▣", false, {}, minWidth = 28.dp)
                JToggleButton("▣", false, {}, minWidth = 28.dp)
            }
        }

        DemoRow("JSplitPane:") {
            JSplitPane(
                first = {
                    JSplitPane(
                        first = { DemoColorPanel(Color(0xFFD9A343), "LEFT", Modifier.fillMaxSize()) },
                        second = { DemoColorPanel(Color(0xFF62B543), "RIGHT", Modifier.fillMaxSize()) },
                        dividerLocation = split2,
                        onDividerLocationChange = { split2 = it },
                        modifier = Modifier.fillMaxSize(),
                    )
                },
                second = {
                    JSplitPane(
                        first = { DemoColorPanel(Color(0xFFF26522), "TOP", Modifier.fillMaxSize()) },
                        second = { DemoColorPanel(Color(0xFF40B6E0), "BOTTOM", Modifier.fillMaxSize()) },
                        orientation = SwingOrientation.Vertical,
                        dividerLocation = split3,
                        onDividerLocationChange = { split3 = it },
                        modifier = Modifier.fillMaxSize(),
                    )
                },
                dividerLocation = split1,
                onDividerLocationChange = { split1 = it },
                modifier = Modifier.width(680.dp).height(180.dp),
            )
        }

        DemoRow("JPanel:") {
            DemoRoundedBox(
                modifier = Modifier.width(180.dp).height(54.dp),
                background = colors.panelBackground.copy(alpha = 0.85f),
            ) {
                JLabel("rounded background")
            }
            Box(
                modifier = Modifier
                    .width(180.dp)
                    .height(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(colors.panelBackground.copy(alpha = 0.85f))
                    .border(1.dp, colors.disabledForeground, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center,
            ) {
                JLabel("rounded border")
            }
        }

        DemoRow("JLabel:") {
            DemoRoundedBox(
                modifier = Modifier.widthIn(min = 170.dp).height(30.dp),
                background = Color(0xFFB8E4F3),
                corner = 999.dp,
            ) {
                JLabel("rounded background", color = Color(0xFF135B76), modifier = Modifier.padding(horizontal = 14.dp))
            }
            Box(
                modifier = Modifier
                    .widthIn(min = 170.dp)
                    .height(30.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .border(2.dp, Color(0xFF135B76), RoundedCornerShape(999.dp))
                    .padding(horizontal = 14.dp),
                contentAlignment = Alignment.Center,
            ) {
                JLabel("rounded border", color = Color(0xFF135B76))
            }
        }
    }
}
