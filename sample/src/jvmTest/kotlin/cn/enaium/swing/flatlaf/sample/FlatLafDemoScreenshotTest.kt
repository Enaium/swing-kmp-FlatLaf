package cn.enaium.swing.flatlaf.sample

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.asSkiaBitmap
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertWidthIsAtLeast
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.runSkikoComposeUiTest
import androidx.compose.ui.unit.dp
import java.io.File
import kotlin.test.Test
import kotlin.test.assertTrue
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

@OptIn(ExperimentalTestApi::class)
class FlatLafDemoScreenshotTest {
    @Test
    fun everyPanelAndSeveralThemesRender() = runSkikoComposeUiTest(size = Size(1380f, 900f)) {
        setContent { App() }
        waitForIdle()
        assertTrue(onAllNodesWithText("Basic Components").fetchSemanticsNodes().isNotEmpty())
        assertTrue(onAllNodesWithText("Themes").fetchSemanticsNodes().isNotEmpty())
        assertTrue(onAllNodesWithText("52 of 52 FlatLaf themes").fetchSemanticsNodes().isNotEmpty())
        onNodeWithText("Square").assertIsDisplayed().assertWidthIsAtLeast(40.dp)
        onNodeWithText("Round").assertIsDisplayed().assertWidthIsAtLeast(40.dp)
        capture("flatlaf-demo-basic.png")

        onNodeWithText("All Themes").performClick()
        waitForIdle()
        onNodeWithText("Dark Themes").performClick()
        waitForIdle()
        assertTrue(onAllNodesWithText("38 of 52 FlatLaf themes").fetchSemanticsNodes().isNotEmpty())
        onNodeWithText("Dark Themes").performClick()
        waitForIdle()
        onNodeWithText("Light Themes").performClick()
        waitForIdle()
        assertTrue(onAllNodesWithText("14 of 52 FlatLaf themes").fetchSemanticsNodes().isNotEmpty())
        onNodeWithText("Light Themes").performClick()
        waitForIdle()
        onNodeWithText("All Themes").performClick()
        waitForIdle()

        val panels = listOf(
            "More Components",
            "Data Components",
            "Tabs",
            "Option Pane",
            "Extras",
        )
        panels.forEach { tab ->
            onNodeWithText(tab).performClick()
            waitForIdle()
            if (tab == "Data Components") {
                onNodeWithText("JTable").performScrollTo()
                waitForIdle()
                onNodeWithText("Not editable").assertIsDisplayed().assertWidthIsAtLeast(70.dp)
                onNodeWithText("Boolean").assertIsDisplayed().assertWidthIsAtLeast(40.dp)
            }
            if (tab == "Tabs") {
                onNodeWithText("Tab type and separators").performScrollTo()
                waitForIdle()
            }
            if (tab == "Option Pane") {
                onNodeWithText("Custom").performScrollTo()
                waitForIdle()
            }
            capture("flatlaf-demo-${tab.lowercase().replace(' ', '-')}.png")
            if (tab == "Tabs") {
                onNodeWithText("Rotation and popup policies").performScrollTo()
                waitForIdle()
                onNodeWithText("Tab 1 content").performScrollTo()
                waitForIdle()
                capture("flatlaf-demo-tabs-policies.png")
            }
        }

        onNodeWithText("Basic Components").performClick()
        waitForIdle()
        onAllNodesWithText("FlatLaf Dark").onFirst().performClick()
        waitForIdle()
        capture("flatlaf-demo-dark.png")

        onNodeWithText("Arc Theme").performScrollTo().performClick()
        waitForIdle()
        capture("flatlaf-demo-arc.png")
    }

    private fun ComposeUiTest.capture(name: String) {
        val bitmap = onRoot().captureToImage()
        val image = Image.makeFromBitmap(bitmap.asSkiaBitmap())
        val data = image.encodeToData(EncodedImageFormat.PNG) ?: error("PNG encoding failed")
        val directory = File("build/screenshots").apply { mkdirs() }
        File(directory, name).writeBytes(data.bytes)
    }
}
