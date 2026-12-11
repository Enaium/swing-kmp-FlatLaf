package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.enaium.swing.SwingBorder
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JOptionPane
import cn.enaium.swing.components.JOptionPaneMessageType
import cn.enaium.swing.components.JOptionPaneOptionType
import cn.enaium.swing.components.JPanel
import cn.enaium.swing.components.JTextField
import cn.enaium.swing.theme.LocalSwingLookAndFeel

private data class OptionPaneRow(
    val title: String,
    val message: String,
    val messageType: JOptionPaneMessageType,
    val optionType: JOptionPaneOptionType,
    val input: Boolean = false,
)

/**
 * The "Option Pane" tab from the FlatLaf demo.
 *
 * Each row embeds an option-pane preview and has a working "Show dialog"
 * action that opens the corresponding Swing KMP JOptionPane.
 */
@Composable
fun OptionPaneDemoPanel() {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    var showTitleBarIcon by remember { mutableStateOf(false) }
    var dialog by remember { mutableStateOf<OptionPaneRow?>(null) }
    val rows = remember {
        listOf(
            OptionPaneRow(
                "Plain",
                "Hello world.",
                JOptionPaneMessageType.Plain,
                JOptionPaneOptionType.Ok,
            ),
            OptionPaneRow(
                "Error",
                "Your PC ran into a problem. Buy a new one.",
                JOptionPaneMessageType.Error,
                JOptionPaneOptionType.OkCancel,
            ),
            OptionPaneRow(
                "Information",
                "Text with\nmultiple lines\n(use \\n to separate lines)",
                JOptionPaneMessageType.Information,
                JOptionPaneOptionType.YesNo,
            ),
            OptionPaneRow(
                "Question",
                "Answer the question. What question? Don't know. Just writing useless text to make this longer than 80 characters.",
                JOptionPaneMessageType.Question,
                JOptionPaneOptionType.YesNoCancel,
            ),
            OptionPaneRow(
                "Warning",
                "<html>I like <b>bold</b>,<br> and I like <i>italic</i>,<br> and I like to have<br> many lines.<br> Lots of lines.</html>",
                JOptionPaneMessageType.Warning,
                JOptionPaneOptionType.OkCancel,
            ),
            OptionPaneRow(
                "Input",
                "Enter whatever you want:",
                JOptionPaneMessageType.Plain,
                JOptionPaneOptionType.OkCancel,
                input = true,
            ),
            OptionPaneRow(
                "Input + icon",
                "Enter something:",
                JOptionPaneMessageType.Information,
                JOptionPaneOptionType.OkCancel,
                input = true,
            ),
            OptionPaneRow(
                "Custom",
                "string\nmulti-\nline string",
                JOptionPaneMessageType.Plain,
                JOptionPaneOptionType.OkCancel,
            ),
        )
    }

    DemoPage {
        DemoHeading("Option Pane")
        DemoHint("Embedded previews mirror JOptionPane message types, options and input variants.")
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            JCheckBox("Show window title bar icon", showTitleBarIcon, { showTitleBarIcon = it })
            DemoHint("Host window decorations are platform-controlled.")
        }

        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                JLabel(
                    text = row.title,
                    modifier = Modifier.width(120.dp).padding(top = 10.dp),
                    fontWeight = FontWeight.Bold,
                )
                JPanel(
                    modifier = Modifier.widthIn(min = 440.dp, max = 560.dp),
                    border = SwingBorder.Line(color = colors.disabledForeground),
                ) {
                    OptionPanePreview(row)
                }
                JButton(
                    "Show dialog",
                    onClick = { dialog = row },
                    minWidth = 96.dp,
                )
            }
        }
    }

    dialog?.let { row ->
        JOptionPane(
            visible = true,
            message = row.message,
            onResult = { _, _ -> dialog = null },
            title = "${row.title} Title",
            messageType = row.messageType,
            optionType = row.optionType,
            input = row.input,
        )
    }
}

@Composable
private fun OptionPanePreview(row: OptionPaneRow) {
    val look = LocalSwingLookAndFeel.current
    val colors = look.colors
    val icon = when (row.messageType) {
        JOptionPaneMessageType.Error -> "!"
        JOptionPaneMessageType.Information -> "i"
        JOptionPaneMessageType.Question -> "?"
        JOptionPaneMessageType.Warning -> "▲"
        JOptionPaneMessageType.Plain -> null
    }
    val iconColor = when (row.messageType) {
        JOptionPaneMessageType.Error -> colors.error
        JOptionPaneMessageType.Warning -> colors.warning
        JOptionPaneMessageType.Information -> colors.info
        JOptionPaneMessageType.Question -> colors.accent
        JOptionPaneMessageType.Plain -> colors.foreground
    }
    Row(
        modifier = Modifier.padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top,
    ) {
        if (icon != null) {
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .padding(top = 2.dp),
                contentAlignment = Alignment.TopCenter,
            ) {
                JLabel(
                    text = icon,
                    color = iconColor,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            JLabel(row.message)
            if (row.input) {
                JTextField("", {}, Modifier.fillMaxWidth())
            }
            if (row.title == "Custom") {
                JCheckBox("check box", false, {})
                JTextField("text field", {}, Modifier.fillMaxWidth())
                JLabel("more text")
            }
            if (row.title == "Custom") {
                JCheckBox("check me", false, {})
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                when (row.optionType) {
                    JOptionPaneOptionType.YesNo -> {
                        JButton("Yes", {}, minWidth = 62.dp)
                        JButton("No", {}, minWidth = 62.dp)
                    }
                    JOptionPaneOptionType.YesNoCancel -> {
                        JButton("Yes", {}, minWidth = 62.dp)
                        JButton("No", {}, minWidth = 62.dp)
                        JButton("Cancel", {}, minWidth = 72.dp)
                    }
                    JOptionPaneOptionType.OkCancel -> {
                        JButton("OK", {}, minWidth = 62.dp)
                        JButton("Cancel", {}, minWidth = 72.dp)
                    }
                    JOptionPaneOptionType.Default, JOptionPaneOptionType.Ok -> {
                        JButton("OK", {}, minWidth = 62.dp)
                    }
                }
            }
        }
    }
}
