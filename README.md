# Swing KMP FlatLaf

Swing KMP FlatLaf adds 52 optional themes to Swing KMP applications on desktop, Android, iOS and the web. Each theme sets the colors and shapes of the controls. In the IntelliJ theme, a default button stays blue on hover and press. In macOS Light, a non-editable combo box has a blue button with white up and down arrows. [Swing KMP](https://github.com/Enaium/swing-kmp) · [FlatLaf](https://www.formdev.com/flatlaf/)

## Dependency

Add the theme package from Maven Central to your `commonMain` dependencies. It also includes the matching Swing KMP core library as a transitive dependency.

```kotlin
implementation("cn.enaium.swing:swing-kmp-FlatLaf:1.0.1")
```

## Choose a theme

| Style | Light preset | Dark preset |
| --- | --- | --- |
| FlatLaf | `FlatLaf.Light` | `FlatLaf.Dark` |
| IntelliJ | `FlatLaf.IntelliJ` | `FlatLaf.Darcula` |
| macOS | `FlatLaf.MacLight` | `FlatLaf.MacDark` |

The other 46 themes include Arc, Dracula and the Material Theme UI Lite collection. To offer a theme picker, use `FlatLaf.catalog`. Each entry provides its `name`, `category`, `dark` flag and `lookAndFeel`. Save the entry’s `id` to remember a user’s choice and restore it with `FlatLaf.theme(id)?.lookAndFeel`.

## Switch themes in Compose

Pass a preset to `SwingTheme` around the screen you want to style. This checkbox switches the controls inside `ThemedScreen` between IntelliJ and Darcula at runtime.

```kotlin
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import cn.enaium.swing.components.JCheckBox
import cn.enaium.swing.flatlaf.FlatLaf
import cn.enaium.swing.theme.SwingTheme

@Composable
fun ThemedScreen(content: @Composable () -> Unit) {
    val dark = remember { mutableStateOf(false) }
    SwingTheme(if (dark.value) FlatLaf.Darcula else FlatLaf.IntelliJ) {
        Column {
            JCheckBox("Dark theme", checked = dark.value, onCheckedChange = { dark.value = it })
            content()
        }
    }
}
```

## Compare themes in the demo

Select a theme in the **Themes** sidebar to apply it across the demo. Use **Light Themes** or **Dark Themes** to narrow the list. The **right-to-left** checkbox lets you inspect the same layout in the opposite direction.

- **Basic Components** and **More Components** show button shapes, text fields, sliders and progress bars. Try the enabled and disabled controls side by side.
- **Data Components** lets you compare square and rounded selections, change the table grid and move focus between a list, a tree and a table.
- **Tabs** lets you change tab placement and rotation. **Option Pane** opens examples of message and input dialogs.
- **Extras** shows a three-state checkbox and a gallery of vector icons. Toggle the red or brighter filter to see its effect on multicolored artwork.

[Kotlin demo examples](sample/src/commonMain/kotlin/cn/enaium/swing/flatlaf/sample/demo) · [Original Java FlatLaf demo](https://github.com/JFormDesigner/FlatLaf/tree/3.8/flatlaf-demo)
