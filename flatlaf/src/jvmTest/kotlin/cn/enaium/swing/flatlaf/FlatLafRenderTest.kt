package cn.enaium.swing.flatlaf

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asSkiaBitmap
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performMouseInput
import androidx.compose.ui.test.runSkikoComposeUiTest
import androidx.compose.ui.unit.dp
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JComboBox
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JPanel
import cn.enaium.swing.components.JPasswordField
import cn.enaium.swing.components.JProgressBar
import cn.enaium.swing.components.JRadioButton
import cn.enaium.swing.components.JSlider
import cn.enaium.swing.components.JSpinner
import cn.enaium.swing.components.JTab
import cn.enaium.swing.components.JTabbedPane
import cn.enaium.swing.components.JTable
import cn.enaium.swing.components.JTableColumn
import cn.enaium.swing.components.JTextField
import cn.enaium.swing.theme.LocalSwingLookAndFeel
import cn.enaium.swing.theme.SwingLookAndFeel
import cn.enaium.swing.theme.SwingTheme
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

@OptIn(ExperimentalTestApi::class)
class FlatLafRenderTest {
    @Test
    fun allThemesApplyToSwingComponents() = runSkikoComposeUiTest(size = Size(920f, 620f)) {
        val theme = androidx.compose.runtime.mutableStateOf<SwingLookAndFeel>(FlatLaf.Light)
        setContent { SwingTheme(theme.value) { FlatLafReference() } }
        FlatLaf.themes.forEach { value ->
            runOnIdle { theme.value = value }
            waitForIdle()
            capture(value)
        }
    }

    @Test
    fun intelliJDefaultButtonKeepsItsAccentOnHoverAndPress() = runSkikoComposeUiTest(size = Size(160f, 70f)) {
        setContent {
            SwingTheme(FlatLaf.IntelliJ) {
                Box(Modifier.padding(8.dp)) {
                    JButton("Confirm", onClick = {}, modifier = Modifier.testTag("confirm"), isDefault = true)
                }
            }
        }
        val button = onNodeWithTag("confirm")
        fun fill(): Color {
            val pixels = button.captureToImage().toPixelMap()
            return pixels[6, pixels.height / 2]
        }
        assertEquals(Color(0xFF478AC9), fill())
        button.performMouseInput { moveTo(center) }
        assertEquals(Color(0xFF3B82C6), fill())
        button.performMouseInput { press() }
        assertEquals(Color(0xFF3270AB), fill())
        button.performMouseInput { release() }
    }

    @Test
    fun lightTextAndPasswordFieldsHaveSquareCorners() = runSkikoComposeUiTest(size = Size(160f, 90f)) {
        setContent {
            SwingTheme(FlatLaf.Light) {
                Column(Modifier.background(Color.Magenta).padding(4.dp)) {
                    JTextField("", {}, Modifier.width(120.dp).testTag("text"))
                    JPasswordField("", {}, Modifier.width(120.dp).testTag("password"))
                }
            }
        }
        for (tag in listOf("text", "password")) {
            val pixels = onNodeWithTag(tag).captureToImage().toPixelMap()
            assertEquals(FlatLaf.Light.colors.fieldBorder, pixels[1, 0], tag)
            assertEquals(FlatLaf.Light.colors.fieldBackground, pixels[1, 1], tag)
        }
    }

    @Test
    fun namedThemesPaintTheirResolvedComponentColors() = runSkikoComposeUiTest(size = Size(160f, 80f)) {
        var theme by mutableStateOf(requireNotNull(FlatLaf.theme("flat-ij-cobalt-2")).lookAndFeel)
        setContent {
            SwingTheme(theme) {
                JPanel(Modifier.fillMaxSize()) {
                    JProgressBar(50, Modifier.width(100.dp).testTag("bar"))
                }
            }
        }
        assertEquals(Color(0xFF001B36), onRoot().captureToImage().toPixelMap()[10, 50])
        runOnIdle { theme = requireNotNull(FlatLaf.theme("flat-ij-vuesion-theme")).lookAndFeel }
        val bar = onNodeWithTag("bar").captureToImage().toPixelMap()
        assertEquals(Color(0xFFECECEE), bar[bar.width / 4, bar.height / 2])
        assertEquals(Color(0xFF303A45), bar[bar.width * 3 / 4, bar.height / 2])
    }

    private fun ComposeUiTest.capture(look: SwingLookAndFeel) {
        val bitmap = onRoot().captureToImage()
        val bar = onNodeWithTag("progress").fetchSemanticsNode().boundsInRoot
        val trackPixel = bitmap.toPixelMap(
            startX = (bar.left + bar.width * 0.75f).toInt(), startY = bar.center.y.toInt(), width = 1, height = 1,
        )
        assertEquals(look.colors.progressTrack, trackPixel[0, 0], look.name)
        val image = Image.makeFromBitmap(bitmap.asSkiaBitmap())
        val data = image.encodeToData(EncodedImageFormat.PNG) ?: error("PNG encoding failed")
        val directory = File("build/screenshots").apply { mkdirs() }
        File(directory, "flatlaf-${look.id}.png").writeBytes(data.bytes)
    }
}

@Composable
private fun FlatLafReference() {
    val look = LocalSwingLookAndFeel.current
    var combo by remember { mutableIntStateOf(0) }
    var check by remember { mutableStateOf(true) }
    var radio by remember { mutableIntStateOf(0) }
    var text by remember { mutableStateOf("FlatLaf theme") }
    var password by remember { mutableStateOf("password") }
    var slider by remember { mutableIntStateOf(55) }
    var spinner by remember { mutableIntStateOf(12) }
    var tab by remember { mutableIntStateOf(0) }

    Box(Modifier.fillMaxSize().background(look.colors.background)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            JLabel("${look.name} · Swing KMP")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                JButton("Enabled", onClick = {})
                JButton("Disabled", onClick = {}, enabled = false)
                JButton("Default", onClick = {}, isDefault = true)
                JCheckBox("Checked", checked = check, onCheckedChange = { check = it })
                JRadioButton("One", selected = radio == 0, onSelectedChange = { radio = 0 })
                JRadioButton("Two", selected = radio == 1, onSelectedChange = { radio = 1 })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                JTextField(text, { text = it }, Modifier.width(170.dp))
                JPasswordField(password, { password = it }, Modifier.width(150.dp))
                JComboBox(
                    items = listOf("Light", "Dark", "IntelliJ", "Darcula"),
                    selectedIndex = combo,
                    onSelectedIndexChange = { combo = it },
                    modifier = Modifier.width(160.dp),
                )
                JSpinner(spinner, { spinner = it }, Modifier.width(80.dp))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                JSlider(slider, { slider = it }, Modifier.width(220.dp))
                JProgressBar(45, Modifier.width(160.dp).testTag("progress"))
                JProgressBar(70, Modifier.width(160.dp), stringPainted = true)
            }
            JTabbedPane(
                tabs = listOf(
                    JTab("Tab 1", content = { JLabel("Tab content", Modifier.padding(12.dp)) }),
                    JTab("Tab 2", content = { JLabel("Second tab", Modifier.padding(12.dp)) }),
                ),
                selectedIndex = tab,
                onSelectedIndexChange = { tab = it },
                modifier = Modifier.width(360.dp).height(100.dp),
            )
            JTable(
                columns = listOf(JTableColumn("Name"), JTableColumn("Value")),
                rows = listOf(listOf("Alpha", "1"), listOf("Beta", "2"), listOf("Gamma", "3")),
                selectedRow = 1,
                onSelectedRowChange = {},
                modifier = Modifier.width(360.dp),
            )
        }
    }
}
