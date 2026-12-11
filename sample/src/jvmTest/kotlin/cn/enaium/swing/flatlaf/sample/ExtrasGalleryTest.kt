package cn.enaium.swing.flatlaf.sample

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onLast
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runSkikoComposeUiTest
import cn.enaium.swing.flatlaf.FlatLaf
import cn.enaium.swing.flatlaf.sample.demo.ExtrasDemoPanel
import cn.enaium.swing.flatlaf.sample.demo.GalleryArt
import cn.enaium.swing.theme.SwingTheme
import java.awt.Color as AwtColor
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class ExtrasGalleryTest {
    @Test
    fun galleryMatchesTaggedDemoOrderAndSizes() {
        assertEquals(
            listOf(
                "Copy", "Colors", "Execute", "Suspend", "Intention bulb", "Quick fix bulb",
                "Abstract class", "Abstract method", "Annotation type", "Annotation type", "CSS", "JavaScript", "XHTML",
                "Error dialog", "Information dialog", "Warning dialog",
            ),
            GalleryArt.icons.map { it.description },
        )
        assertEquals(List(13) { 16 } + List(3) { 32 }, GalleryArt.icons.map { it.side })
    }

    @Test
    fun paintedColorsFollowThemeAndFilterControls() = runSkikoComposeUiTest(size = Size(900f, 650f)) {
        val look = mutableStateOf(FlatLaf.Light)
        setContent { SwingTheme(look.value) { ExtrasDemoPanel() } }

        fun swatches(): List<Int> {
            val pixels = onNodeWithContentDescription("Colors").captureToImage().toPixelMap()
            return listOf(4 to 4, 11 to 4, 4 to 11, 11 to 11).map { (x, y) ->
                pixels[x * pixels.width / 16, y * pixels.height / 16].toArgb() and 0xffffff
            }
        }

        val light = listOf(0x59A869, 0xEDA200, 0x389FD6, 0xDB5860)
        assertEquals(light, swatches())
        onNodeWithText("Toggle RED").performClick()
        val red = swatches()
        assertEquals(4, red.distinct().size)
        for ((original, filtered) in light.zip(red)) {
            val source = Color(original or 0xff000000.toInt())
            val tint = Color(filtered or 0xff000000.toInt())
            assertTrue(tint.red > tint.green && tint.green == tint.blue)
            val originalSum = maxOf(source.red, source.green, source.blue) + minOf(source.red, source.green, source.blue)
            assertTrue(abs(originalSum - (tint.red + tint.green)) < 0.01f)
        }

        onNodeWithText("Toggle brighter").performClick()
        assertEquals(light.map { AwtColor(it).brighter().brighter().rgb and 0xffffff }, swatches())
        onNodeWithText("Toggle brighter").performClick()
        assertEquals(light, swatches())

        runOnIdle { look.value = FlatLaf.Dark }
        assertEquals(listOf(0x499C54, 0xF0A732, 0x3592C4, 0xC75450), swatches())
        runOnIdle { look.value = requireNotNull(FlatLaf.theme("flat-ij-dracula")).lookAndFeel }
        assertEquals(listOf(0x2FC864, 0xF1FA8C, 0x5DA3F4, 0xFF5554), swatches())

        // The instance-specific rainbow uses the same cut-out information symbol.
        val rainbow = onAllNodesWithContentDescription("Information dialog").onLast().captureToImage().toPixelMap()
        fun pixel(x: Int, y: Int) = rainbow[x * rainbow.width / 32, y * rainbow.height / 32]
        assertEquals(pixel(0, 0), pixel(16, 9))
        assertEquals(pixel(0, 0), pixel(16, 20))
        assertTrue(pixel(8, 16) != pixel(0, 0))
    }
}
