package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cn.enaium.swing.components.JButton
import cn.enaium.swing.components.JComboBox
import cn.enaium.swing.components.JLabel
import cn.enaium.swing.components.JTextField

/** The "New" dialog content from the FlatLaf demo. */
@Composable
fun NewDemoDialog(
    onOk: () -> Unit,
    onCancel: () -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var packageName by remember { mutableStateOf("com.myapp") }
    var type by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            JLabel("Name:", modifier = Modifier.width(90.dp))
            JTextField(name, { name = it }, Modifier.weight(1f))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            JLabel("Package:", modifier = Modifier.width(90.dp))
            JComboBox(
                items = listOf(
                    "com.myapp",
                    "com.myapp.core",
                    "com.myapp.ui",
                    "com.myapp.util",
                    "com.myapp.extras",
                    "com.myapp.components",
                    "com.myapp.dialogs",
                    "com.myapp.windows",
                ),
                selectedIndex = 0,
                onSelectedIndexChange = {},
                editable = true,
                text = packageName,
                onTextChange = { packageName = it },
                modifier = Modifier.weight(1f),
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            JLabel("Type:", modifier = Modifier.width(90.dp))
            JComboBox(
                items = listOf(
                    "Class",
                    "Interface",
                    "Package",
                    "Annotation",
                    "Enum",
                    "Record",
                    "Java Project",
                    "Project",
                    "Folder",
                    "File",
                ),
                selectedIndex = type,
                onSelectedIndexChange = { type = it },
                modifier = Modifier.weight(1f),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
        ) {
            JButton("OK", onOk, minWidth = 76.dp)
            JButton("Cancel", onCancel, minWidth = 76.dp)
        }
    }
}
