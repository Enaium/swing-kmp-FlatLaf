package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JButtonType
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JComboBox
import cn.enaium.swing.components.JEditorContentType
import cn.enaium.swing.components.JEditorPane
import cn.enaium.swing.components.JFormattedTextField
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JPasswordField
import cn.enaium.swing.components.JRadioButton
import cn.enaium.swing.components.JSpinner
import cn.enaium.swing.components.JTextArea
import cn.enaium.swing.components.JTextField
import cn.enaium.swing.components.JTextPane
import cn.enaium.swing.theme.LocalSwingLookAndFeel

/**
 * The "Basic Components" tab from the FlatLaf demo.
 *
 * Every row mirrors the upstream JFormDesigner layout: labels, buttons,
 * selection controls, editors, hints, icons, text-field extras and typography.
 */
@Composable
fun BasicComponentsPanel() {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    var lastAction by remember { mutableStateOf("Ready") }
    var checkEnabled by remember { mutableStateOf(false) }
    var checkSelected by remember { mutableStateOf(true) }
    var radio by remember { mutableIntStateOf(0) }
    var editableCombo by remember { mutableIntStateOf(0) }
    var editableComboText by remember { mutableStateOf("Editable") }
    var combo3 by remember { mutableIntStateOf(0) }
    var combo4 by remember { mutableIntStateOf(0) }
    var combo5 by remember { mutableIntStateOf(0) }
    var spinner by remember { mutableIntStateOf(42) }
    var spinnerDisabled by remember { mutableIntStateOf(42) }
    var text1 by remember { mutableStateOf("Editable") }
    var text3 by remember { mutableStateOf("Not editable") }
    var formatted1 by remember { mutableStateOf("Editable") }
    var formatted3 by remember { mutableStateOf("Not editable") }
    var password1 by remember { mutableStateOf("Editable") }
    var password3 by remember { mutableStateOf("Not editable") }
    var area1 by remember { mutableStateOf("Editable") }
    var area2 by remember { mutableStateOf("Disabled") }
    var area3 by remember { mutableStateOf("Not editable") }
    var area4 by remember { mutableStateOf("Not editable disabled") }
    var editor1 by remember { mutableStateOf("Editable") }
    var editor2 by remember { mutableStateOf("Disabled") }
    var editor3 by remember { mutableStateOf("Not editable") }
    var editor4 by remember { mutableStateOf("Not editable disabled") }
    var textPane1 by remember { mutableStateOf(AnnotatedString("Editable")) }
    var textPane2 by remember { mutableStateOf(AnnotatedString("Disabled")) }
    var textPane3 by remember { mutableStateOf(AnnotatedString("Not editable")) }
    var textPane4 by remember { mutableStateOf(AnnotatedString("Not editable disabled")) }

    DemoPage {
        DemoHeading("Basic Components")
        DemoHint(lastAction)

        DemoRow("JLabel:") {
            JLabel("Enabled")
            JLabel("Disabled", enabled = false)
        }

        DemoRow("JButton:") {
            JButton("Enabled", { lastAction = "Enabled button clicked" })
            JButton("Disabled", {}, enabled = false)
            JButton("Square", { lastAction = "Square button clicked" }, type = JButtonType.Square)
            JButton("Round", { lastAction = "Round button clicked" }, type = JButtonType.Round)
            JButton("Help", { lastAction = "Help button clicked" }, type = JButtonType.Help)
            JButton("Help", {}, enabled = false, type = JButtonType.Help)
        }

        DemoRow("JCheckBox:") {
            JCheckBox("Enabled", checkEnabled, { checkEnabled = it })
            JCheckBox("Disabled", false, {}, enabled = false)
            JCheckBox("Selected", checkSelected, { checkSelected = it })
            JCheckBox("Selected disabled", true, {}, enabled = false)
        }

        DemoRow("JRadioButton:") {
            JRadioButton("Enabled", radio == 0, { radio = 0 })
            JRadioButton("Disabled", false, {}, enabled = false)
            JRadioButton("Selected", radio == 1, { radio = 1 })
            JRadioButton("Selected disabled", true, {}, enabled = false)
        }

        DemoRow("JComboBox:") {
            JComboBox(
                items = listOf("Editable", "a", "bb", "ccc"),
                selectedIndex = editableCombo,
                onSelectedIndexChange = { editableCombo = it },
                editable = true,
                text = editableComboText,
                onTextChange = { editableComboText = it },
                modifier = Modifier.width(DemoFieldWidth),
            )
            JComboBox(
                items = listOf("Disabled", "a", "bb", "ccc"),
                selectedIndex = 0,
                onSelectedIndexChange = {},
                editable = true,
                modifier = Modifier.width(DemoFieldWidth),
                enabled = false,
            )
            JComboBox(
                items = listOf("Not editable", "a", "bb", "ccc"),
                selectedIndex = combo3,
                onSelectedIndexChange = { combo3 = it },
                modifier = Modifier.width(DemoFieldWidth),
            )
            JComboBox(
                items = listOf("Not editable disabled", "a", "bb", "ccc"),
                selectedIndex = combo4,
                onSelectedIndexChange = { combo4 = it },
                modifier = Modifier.width(DemoFieldWidth),
                enabled = false,
            )
            JComboBox(
                items = listOf("Wide popup if text is longer", "aa", "bbb", "cccc"),
                selectedIndex = combo5,
                onSelectedIndexChange = { combo5 = it },
                modifier = Modifier.width(DemoFieldWidth),
            )
        }

        DemoRow("JSpinner:") {
            JSpinner(spinner, { spinner = it }, Modifier.width(DemoFieldWidth))
            JSpinner(spinnerDisabled, { spinnerDisabled = it }, Modifier.width(DemoFieldWidth), enabled = false)
            JTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.width(DemoFieldWidth),
                placeholder = "Placeholder",
            )
        }

        DemoRow("JTextField:") {
            JTextField(text1, { text1 = it }, Modifier.width(DemoFieldWidth))
            JTextField("Disabled", {}, Modifier.width(DemoFieldWidth), enabled = false)
            JTextField(text3, { text3 = it }, Modifier.width(DemoFieldWidth), editable = false)
            JTextField("Not editable disabled", {}, Modifier.width(DemoFieldWidth), enabled = false, editable = false)
            JTextField("", {}, Modifier.width(DemoFieldWidth), placeholder = "Placeholder")
        }

        DemoRow("JFormattedTextField:") {
            JFormattedTextField(formatted1, { formatted1 = it }, Modifier.width(DemoFieldWidth))
            JFormattedTextField("Disabled", {}, Modifier.width(DemoFieldWidth), enabled = false)
            JFormattedTextField(formatted3, { formatted3 = it }, Modifier.width(DemoFieldWidth), editable = false)
            JFormattedTextField("Not editable disabled", {}, Modifier.width(DemoFieldWidth), enabled = false, editable = false)
            JFormattedTextField("", {}, Modifier.width(DemoFieldWidth), placeholder = "Placeholder")
        }

        DemoRow("JPasswordField:") {
            JPasswordField(password1, { password1 = it }, Modifier.width(DemoFieldWidth), showRevealButton = true)
            JPasswordField("Disabled", {}, Modifier.width(DemoFieldWidth), enabled = false)
            JPasswordField(password3, { password3 = it }, Modifier.width(DemoFieldWidth), editable = false)
            JPasswordField("Not editable disabled", {}, Modifier.width(DemoFieldWidth), enabled = false, editable = false)
            JPasswordField("", {}, Modifier.width(DemoFieldWidth), placeholder = "Placeholder")
        }

        DemoRow("JTextArea:") {
            JTextArea(area1, { area1 = it }, Modifier.width(DemoFieldWidth).height(54.dp), rows = 2)
            JTextArea(area2, { area2 = it }, Modifier.width(DemoFieldWidth).height(54.dp), rows = 2, enabled = false)
            JTextArea(area3, { area3 = it }, Modifier.width(DemoFieldWidth).height(54.dp), rows = 2, editable = false)
            JTextArea(area4, { area4 = it }, Modifier.width(DemoFieldWidth).height(54.dp), rows = 2, enabled = false, editable = false)
            JTextArea("No scroll pane", {}, Modifier.width(DemoFieldWidth).height(54.dp), rows = 2)
        }

        DemoRow("JEditorPane:") {
            JEditorPane(
                text = editor1,
                modifier = Modifier.width(DemoFieldWidth).height(54.dp),
                editable = true,
                onTextChange = { editor1 = it },
            )
            JEditorPane(
                text = editor2,
                modifier = Modifier.width(DemoFieldWidth).height(54.dp),
                enabled = false,
            )
            JEditorPane(
                text = editor3,
                modifier = Modifier.width(DemoFieldWidth).height(54.dp),
                editable = false,
            )
            JEditorPane(
                text = editor4,
                modifier = Modifier.width(DemoFieldWidth).height(54.dp),
                enabled = false,
                editable = false,
            )
            JEditorPane(
                text = "<html>JEditorPane HTML<br>Sample <b>content</b><br> <u>text</u> with <a href=\"#\">link</a></html>",
                modifier = Modifier.width(DemoFieldWidth).height(54.dp),
                contentType = JEditorContentType.Html,
            )
        }

        DemoRow("JTextPane:") {
            JTextPane(textPane1, Modifier.width(DemoFieldWidth).height(54.dp), editable = true, onTextChange = { textPane1 = it })
            JTextPane(textPane2, Modifier.width(DemoFieldWidth).height(54.dp), enabled = false)
            JTextPane(textPane3, Modifier.width(DemoFieldWidth).height(54.dp), editable = false)
            JTextPane(textPane4, Modifier.width(DemoFieldWidth).height(54.dp), enabled = false, editable = false)
            JTextPane(
                buildAnnotatedString {
                    append("JTextPane with ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append("bold") }
                    append(" and ")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append("italic") }
                    append(" spans.")
                },
                Modifier.width(DemoFieldWidth).height(54.dp),
            )
        }

        DemoRow("Error/warning/success:") {
            JTextField("", {}, Modifier.width(DemoFieldWidth), leadingIcon = DemoIcons.dot(colors.error))
            JTextField("", {}, Modifier.width(DemoFieldWidth), leadingIcon = DemoIcons.dot(colors.warning))
            JTextField("", {}, Modifier.width(DemoFieldWidth), leadingIcon = DemoIcons.dot(colors.success))
        }

        DemoRow("Leading/trailing icons:") {
            JTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.width(DemoFieldWidth),
                placeholder = "Search",
                leadingIcon = DemoIcons.search(colors.icon),
            )
            JTextField(
                value = "text",
                onValueChange = {},
                modifier = Modifier.width(DemoFieldWidth),
                trailingIcon = DemoIcons.bookmark(colors.icon),
            )
            JTextField(
                value = "text",
                onValueChange = {},
                modifier = Modifier.width(DemoFieldWidth),
                leadingIcon = DemoIcons.user(colors.icon),
                trailingIcon = DemoIcons.bookmark(colors.icon),
            )
        }

        DemoRow("Leading/trailing comp.:") {
            JTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.width(DemoFieldWidth),
                placeholder = "Search",
                leadingIcon = DemoIcons.search(colors.icon),
                showClearButton = true,
            )
            JTextField(
                value = "clear me",
                onValueChange = {},
                modifier = Modifier.width(DemoFieldWidth),
                showClearButton = true,
            )
        }

        DemoSection(
            title = "Typography / Fonts",
            hint = "Sizes and weights change with the active FlatLaf theme.",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TypeLabel("H00", 48.sp, FontWeight.Normal)
                TypeLabel("H0", 36.sp, FontWeight.Normal)
                TypeLabel("H1", 30.sp, FontWeight.Normal)
                TypeLabel("H2", 24.sp, FontWeight.Normal)
                TypeLabel("H3", 20.sp, FontWeight.Normal)
                TypeLabel("H4", 16.sp, FontWeight.Normal)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TypeLabel("light", 20.sp, FontWeight.Light)
                TypeLabel("semibold", 20.sp, FontWeight.SemiBold)
                TypeLabel("default", 13.sp, FontWeight.Normal)
                TypeLabel("medium", 12.sp, FontWeight.Normal, 0.9f)
                TypeLabel("small", 11.sp, FontWeight.Normal)
                TypeLabel("mini", 10.sp, FontWeight.Normal)
                BasicText(
                    text = "monospaced",
                    style = TextStyle(
                        color = colors.foreground,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace,
                    ),
                )
            }
        }

        DemoRow("HTML label:") {
            JLabel("<html>JLabel HTML<br>Sample <b>content</b><br><u>text</u> with <a href=\"#\">link</a></html>")
        }
    }
}

@Composable
private fun TypeLabel(
    text: String,
    size: androidx.compose.ui.unit.TextUnit,
    weight: FontWeight,
    alpha: Float = 1f,
) {
    val look = LocalSwingLookAndFeel.current
    JLabel(
        text = text,
        fontSize = size,
        fontWeight = weight,
        color = look.colors.foreground.copy(alpha = alpha),
    )
}
