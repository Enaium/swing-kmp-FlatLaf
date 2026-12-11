/* Adapted from FlatLaf 3.8 FlatIconColors and the IntelliJ theme color palettes.
 * See resources/licenses/FlatLaf-Gallery.txt for source attribution and licenses.
 */
package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.ui.graphics.Color

internal enum class GalleryInk {
    ActionRed, ActionYellow, ActionGreen, ActionBlue, ActionGrey,
    ObjectGrey, ObjectBlue, ObjectGreen, ObjectYellow, ObjectPink, ObjectRed, ObjectBlackText,
}

internal enum class GalleryFilter { None, Red, Brighter }

internal fun galleryColors(themeId: String, dark: Boolean, filter: GalleryFilter): (GalleryInk) -> Color {
    val rgb = themePalette(themeId, dark)
    val colors = Array(rgb.size) { i ->
        val red = rgb[i] shr 16
        val green = rgb[i] shr 8 and 255
        val blue = rgb[i] and 255
        when (filter) {
            GalleryFilter.None -> Color(red, green, blue)
            GalleryFilter.Red -> {
                val lightness = (maxOf(red, green, blue) + minOf(red, green, blue)) / 510f
                Color.hsl(0f, 0.7f, lightness)
            }
            GalleryFilter.Brighter -> {
                // java.awt.Color.brighter() twice. Only all-black raises a zero channel.
                val black = rgb[i] == 0
                Color(brighterTwice(red, black), brighterTwice(green, black), brighterTwice(blue, black))
            }
        }
    }
    return { colors[it.ordinal] }
}

private fun brighterTwice(channel: Int, black: Boolean): Int {
    if (black) return 4 // black -> (3, 3, 3) -> (4, 4, 4)
    if (channel == 0) return 0
    val first = (maxOf(channel, 3) / 0.7).toInt().coerceAtMost(255)
    return (first / 0.7).toInt().coerceAtMost(255)
}

// FlatSVGIcon maps each source RGB to an Actions.* or Objects.* key before applying the
// filter. Keep RGB in GalleryInk order. Opacity comes from each SVG layer.
private fun themePalette(themeId: String, dark: Boolean): IntArray = when (themeId) {
    "flat-ij-carbon" -> intArrayOf(
        0xFF4262, 0xE1E797, 0x52B455, 0x44A6D2, 0xBAC8CB,
        0x808C97, 0x2F7A99, 0x27B26F, 0xE1E797, 0xF98B9E, 0xC6455A, 0x0B1015,
    )
    "flat-ij-cyan" -> intArrayOf(
        0xE0516B, 0xE3B610, 0x29A66C, 0x348DEF, 0x696D78,
        0x858994, 0x499DF2, 0x1EB070, 0xE6BA29, 0xF070A5, 0xDE4765, 0x26282B,
    )
    "flat-ij-darkflattheme" -> intArrayOf(
        0xBA5249, 0xB09B45, 0x6EA35A, 0x6888C9, 0x8F8F9F,
        0x8F8F9F, 0x6888C9, 0x6EA35A, 0xB09B45, 0xC46872, 0xBA5249, 0x333343,
    )
    "flat-ij-darkpurple" -> intArrayOf(
        0xC63A5D, 0xCABA2D, 0x25AD6B, 0x4D85FF, 0xA4A1B3,
        0x9790AD, 0x598BFF, 0x239E62, 0xCABA2D, 0xF98B9E, 0xC63A5D, 0x000000,
    )
    "flat-ij-dracula" -> intArrayOf(
        0xFF5554, 0xF1FA8C, 0x2FC864, 0x5DA3F4, 0x858994,
        0x858994, 0x5DA3F4, 0x2FC864, 0xF1FA8C, 0xFF79C6, 0xFF5554, 0x282A35,
    )
    "flat-ij-gradianto-dark-fuchsia" -> intArrayOf(
        0xC75450, 0xF0A732, 0x499C54, 0x3592C4, 0xAFB1B3,
        0xA098A0, 0x55A9C2, 0x009C0E, 0xBE9418, 0xD16979, 0x774199, 0x131313,
    )
    "flat-ij-gradianto-deep-ocean" -> intArrayOf(
        0xC75450, 0xF0A732, 0x499C54, 0x3592C4, 0xAFB1B3,
        0xE3E3E3, 0x4FC3F7, 0x76DA84, 0xFFCA57, 0xFF97B1, 0xFF7274, 0x2E2E2E,
    )
    "flat-ij-gradianto-midnight-blue" -> intArrayOf(
        0xC75450, 0xF0A732, 0x499C54, 0x3592C4, 0xAFB1B3,
        0xD6D6D6, 0x4FC3F7, 0x76DA84, 0xFFCA57, 0xFF97B1, 0xFF7274, 0x2E2E2E,
    )
    "flat-ij-gradianto-nature-green" -> intArrayOf(
        0xC75450, 0xF0A732, 0x499C54, 0x3592C4, 0xAFB1B3,
        0xE3E3E3, 0x4FC3F7, 0x76DA84, 0xFFCA57, 0xDE6DC2, 0xE07483, 0x2E2E2E,
    )
    "flat-ij-gruvbox-dark-hard" -> intArrayOf(
        0xFB4934, 0xFABD2F, 0x98971A, 0x458588, 0x928374,
        0x928374, 0x458588, 0x98971A, 0xFABD2F, 0xD3869B, 0xFB4934, 0x000000,
    )
    "flat-ij-highcontrast" -> intArrayOf(
        0xFF3633, 0xFFD333, 0x00E61F, 0x00EAFF, 0xFFFFFF,
        0xFFFFFF, 0x00EAFF, 0x00E61F, 0xFFD333, 0xFF8FA2, 0xFF4340, 0x000000,
    )
    "flat-ij-lightflattheme" -> intArrayOf(
        0xD96462, 0xCC9B14, 0x63994D, 0x5C85CC, 0x777787,
        0x777787, 0x5C85CC, 0x63994D, 0xCC9B14, 0xD96275, 0xD96462, 0x383848,
    )
    "flat-ij-material-theme-ui-lite-arc-dark" -> intArrayOf(
        0xCF6A4C, 0xF9EE98, 0x8F9D6A, 0x7587A6, 0x8B9EB5,
        0x747C84, 0x7587A6, 0x8F9D6A, 0xF9EE98, 0x9B859D, 0xCF6A4C, 0xD3DAE3,
    )
    "flat-ij-material-theme-ui-lite-atom-one-dark" -> intArrayOf(
        0xE06C75, 0xE5C17C, 0x98C379, 0x61AEEF, 0x979FAD,
        0x59626F, 0x61AEEF, 0x98C379, 0xE5C17C, 0xC679DD, 0xE06C75, 0x979FAD,
    )
    "flat-ij-material-theme-ui-lite-atom-one-light" -> intArrayOf(
        0xE4564A, 0xC18401, 0x50A14E, 0x4078F2, 0x7F7F7F,
        0xA0A1A7, 0x4078F2, 0x50A14E, 0xC18401, 0xA626A4, 0xE4564A, 0x232324,
    )
    "flat-ij-material-theme-ui-lite-dracula" -> intArrayOf(
        0xFF79C5, 0x8AFF80, 0xFEFF80, 0x8AFF80, 0x6272A4,
        0x6272A4, 0x8AFF80, 0xFEFF80, 0x8AFF80, 0xFF79C5, 0xFF79C5, 0xF8F8F2,
    )
    "flat-ij-material-theme-ui-lite-github" -> intArrayOf(
        0x22863A, 0x6F42C1, 0x032F62, 0x6F42C1, 0x292D31,
        0x6A737D, 0x6F42C1, 0x032F62, 0x6F42C1, 0xD73A49, 0x22863A, 0x5B6168,
    )
    "flat-ij-material-theme-ui-lite-github-dark" -> intArrayOf(
        0x85E89D, 0xB392F0, 0x79B8FF, 0xB392F0, 0x959DA5,
        0x959DA5, 0xB392F0, 0x79B8FF, 0xB392F0, 0xF97583, 0x85E89D, 0xE1E4E8,
    )
    "flat-ij-material-theme-ui-lite-light-owl" -> intArrayOf(
        0x994CC3, 0x0C969B, 0xC96765, 0x4876D6, 0x90A7B2,
        0x989FB1, 0x4876D6, 0xC96765, 0x0C969B, 0x994CC3, 0x994CC3, 0x403F53,
    )
    "flat-ij-material-theme-ui-lite-material-darker" -> intArrayOf(
        0xF07178, 0xFFCB6B, 0xC3E88D, 0x82AAFF, 0x727272,
        0x616161, 0x82AAFF, 0xC3E88D, 0xFFCB6B, 0xC792EA, 0xF07178, 0xB0BEC5,
    )
    "flat-ij-material-theme-ui-lite-material-deep-ocean" -> intArrayOf(
        0xF07178, 0xFFCB6B, 0xC3E88D, 0x82AAFF, 0x4B526D,
        0x717CB4, 0x82AAFF, 0xC3E88D, 0xFFCB6B, 0xC792EA, 0xF07178, 0x8F93A2,
    )
    "flat-ij-material-theme-ui-lite-material-lighter" -> intArrayOf(
        0xE53935, 0xF6A434, 0x91B859, 0x6182B8, 0x94A7B0,
        0xAABFC9, 0x6182B8, 0x91B859, 0xF6A434, 0x7C4DFF, 0xE53935, 0x546E7A,
    )
    "flat-ij-material-theme-ui-lite-material-oceanic" -> intArrayOf(
        0xF07178, 0xFFCB6B, 0xC3E88D, 0x82AAFF, 0x607D8B,
        0x546E7A, 0x82AAFF, 0xC3E88D, 0xFFCB6B, 0xC792EA, 0xF07178, 0xB0BEC5,
    )
    "flat-ij-material-theme-ui-lite-material-palenight" -> intArrayOf(
        0xF07178, 0xFFCB6B, 0xC3E88D, 0x82AAFF, 0x676E95,
        0x676E95, 0x82AAFF, 0xC3E88D, 0xFFCB6B, 0xC792EA, 0xF07178, 0xA6ACCD,
    )
    "flat-ij-material-theme-ui-lite-monokai-pro" -> intArrayOf(
        0xFF6188, 0x78DCE8, 0xFFD866, 0xA9DC76, 0x939293,
        0x727072, 0xA9DC76, 0xFFD866, 0x78DCE8, 0xFF6188, 0xFF6188, 0xFCFCFA,
    )
    "flat-ij-material-theme-ui-lite-moonlight" -> intArrayOf(
        0xFF757F, 0xFFBD76, 0x7AF8CA, 0x70B0FF, 0xA9B8E8,
        0x7E8EDA, 0x70B0FF, 0x7AF8CA, 0xFFBD76, 0xBAACFF, 0xFF757F, 0xC8D3F5,
    )
    "flat-ij-material-theme-ui-lite-night-owl" -> intArrayOf(
        0x7FDBCA, 0xADDB67, 0xECC48D, 0x82AAFF, 0x5F7E97,
        0x637777, 0x82AAFF, 0xECC48D, 0xADDB67, 0xC792EA, 0x7FDBCA, 0xD6DEEB,
    )
    "flat-ij-material-theme-ui-lite-solarized-dark" -> intArrayOf(
        0x268BD2, 0xB58900, 0x2AA198, 0xB58900, 0x586E75,
        0x657B83, 0xB58900, 0x2AA198, 0xB58900, 0x859900, 0x268BD2, 0x839496,
    )
    "flat-ij-material-theme-ui-lite-solarized-light" -> intArrayOf(
        0x268BD2, 0x657B83, 0x2AA198, 0xB58900, 0x93A1A1,
        0x93A1A1, 0xB58900, 0x2AA198, 0x657B83, 0x859900, 0x268BD2, 0x586E75,
    )
    "flat-ij-materialtheme" -> intArrayOf(
        0xE0516B, 0xE3B610, 0x29A66C, 0x348DEF, 0xA4AABB,
        0xA4AABB, 0x499DF2, 0x1EB070, 0xE6BA29, 0xF070A5, 0xDE4765, 0x0D0E11,
    )
    "flat-ij-monocai" -> intArrayOf(
        0xFF6188, 0xFFD866, 0xA9DC76, 0x78DCE8, 0x727072,
        0x727072, 0x78DCE8, 0xA9DC76, 0xFFD866, 0xF98B9E, 0xC4265E, 0x000000,
    )
    "flat-ij-nord" -> intArrayOf(
        0xBF616A, 0xEBCB8B, 0xA3BE8C, 0x88C0D0, 0x7B88A1,
        0x7B88A1, 0x88C0D0, 0xA3BE8C, 0xEBCB8B, 0xF98B9E, 0xBF616A, 0x2E3440,
    )
    "flat-ij-solarizeddark" -> intArrayOf(
        0xDC322F, 0xB58900, 0x859900, 0x268BD2, 0x93A1A1,
        0x93A1A1, 0x268BD2, 0x859900, 0xB58900, 0xD33682, 0xDC322F, 0x002B36,
    )
    "flat-ij-solarizedlight" -> intArrayOf(
        0xDC322F, 0xB58900, 0x859900, 0x268BD2, 0x586E75,
        0x657B83, 0x268BD2, 0x859900, 0xB58900, 0xD33682, 0xDC322F, 0x002B36,
    )
    "flat-ij-spacegray" -> intArrayOf(
        0xBF616A, 0xEBCB8B, 0x99BD8E, 0x7FA1B3, 0xA7ADBA,
        0xA7ADBA, 0x7FA1B3, 0x99BD8E, 0xEBCB8B, 0xB487A1, 0xBF616A, 0x000000,
    )
    "flat-ij-vuesion-theme" -> intArrayOf(
        0xC82600, 0xF3C811, 0x40BF77, 0x216FE0, 0xECECEE,
        0xECECEE, 0x216FE0, 0x40BF77, 0xF3C811, 0xFF92BB, 0xE84606, 0x0C1014,
    )
    else -> if (dark) intArrayOf(
        0xC75450, 0xF0A732, 0x499C54, 0x3592C4, 0xAFB1B3,
        0x9AA7B0, 0x40B6E0, 0x62B543, 0xF4AF3D, 0xF98B9E, 0xF26522, 0x231F20,
    ) else intArrayOf(
        0xDB5860, 0xEDA200, 0x59A869, 0x389FD6, 0x6E6E6E,
        0x9AA7B0, 0x40B6E0, 0x62B543, 0xF4AF3D, 0xF98B9E, 0xF26522, 0x231F20,
    )
}
