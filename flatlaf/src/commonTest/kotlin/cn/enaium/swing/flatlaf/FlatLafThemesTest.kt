package cn.enaium.swing.flatlaf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class FlatLafThemesTest {
    @Test
    fun exposesTheCompleteFlatLafDemoCatalog() {
        assertNotNull(FlatLaf.theme("flat-light"))
        assertNotNull(FlatLaf.theme("flat-mac-dark"))
        assertNotNull(FlatLaf.theme("flat-ij-arc-theme"))
        assertNotNull(FlatLaf.theme("flat-ij-material-theme-ui-lite-github-dark"))

        assertEquals(6, FlatLaf.coreThemes.size)
        assertEquals(46, FlatLaf.intellijThemes.size)
        assertEquals(52, FlatLaf.themes.size)
        assertEquals(52, FlatLaf.catalog.size)
        assertEquals(FlatLaf.catalog.size, FlatLaf.catalog.map { it.id }.distinct().size)
        assertTrue(FlatLaf.themes.all { it.style.flatSurfaces })
        assertEquals("FlatLaf Light", FlatLaf.themes.first().name)
        assertTrue(FlatLaf.themes.any { it.name == "Xcode-Dark" })
    }

    @Test
    fun themeCategoriesMatchTheFlatLafDemo() {
        assertEquals("Core Themes", FlatLaf.coreThemes.first().category)
        assertTrue(FlatLaf.intellijThemes.any { it.category == "IntelliJ Themes" })
        assertTrue(FlatLaf.intellijThemes.any { it.category == "Material Theme UI Lite" })
        assertEquals(
            listOf("IntelliJ Themes", "Material Theme UI Lite"),
            FlatLaf.intellijThemes.map { it.category }.distinct(),
        )
        assertTrue(FlatLaf.catalog.all { it.dark == it.lookAndFeel.dark })
        assertTrue(FlatLaf.catalog.all { it.name.isNotBlank() })
    }

    @Test
    fun intelliJAndMacUseFilledControls() {
        assertTrue(FlatLaf.IntelliJ.style.filledSelectionControls)
        assertTrue(FlatLaf.IntelliJ.style.filledDefaultButtons)
        assertTrue(FlatLaf.MacDark.style.filledSelectionControls)
        assertTrue(FlatLaf.Darcula.style.filledDefaultButtons)
        assertTrue(FlatLaf.intellijThemes.all { it.lookAndFeel.style.filledDefaultButtons })
    }
}
