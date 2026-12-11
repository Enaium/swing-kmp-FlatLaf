/*
 * SVG artwork copyright 2000-2021 JetBrains s.r.o., licensed under Apache-2.0.
 * Adapted from the FlatLaf 3.8 demo/extras/svg directory. The coordinates below
 * include the SVG group transforms. See resources/licenses/FlatLaf-Gallery.txt.
 */
package cn.enaium.swing.flatlaf.sample.demo

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

internal class GalleryArtwork(
    val description: String,
    val side: Int,
    private vararg val layers: GalleryLayer,
) {
    fun draw(scope: DrawScope, color: (GalleryInk) -> Color) = with(scope) {
        scale(size.width / side, size.height / side, pivot = Offset.Zero) {
            for (layer in layers) drawPath(layer.path, color(layer.ink), alpha = layer.opacity)
        }
    }
}

internal class GalleryLayer(val ink: GalleryInk, val path: Path, val opacity: Float)

@Composable
internal fun GalleryIcon(artwork: GalleryArtwork, color: (GalleryInk) -> Color) {
    Canvas(Modifier.size(artwork.side.dp), contentDescription = artwork.description) {
        artwork.draw(this, color)
    }
}

private fun layer(ink: GalleryInk, data: String, opacity: Float = 1f, masked: Boolean = false): GalleryLayer {
    val path = PathParser().parsePathString(data).toPath().apply { fillType = PathFillType.EvenOdd }
    // The abstract class/method SVGs mask the middle stripe with an opaque 8 x 14 rectangle.
    val clipped = if (masked) Path.combine(PathOperation.Intersect, path, abstractMask) else path
    return GalleryLayer(ink, clipped, opacity)
}

private val abstractMask = Path().apply { addRect(Rect(4f, 1f, 12f, 15f)) }

private const val bulbBand =
    "M5 12 H11 V13 H5 Z"

private const val bulbBase =
    "M5.5 14 L10.5 14 L10.5 14 C10.5 14.5522847 10.0522847 15 9.5 15 L6.5 15 C5.94771525 15 5.5 14.5522847 5.5 14 " +
    "Z"

private const val bulbGlass =
    "M13 5.2 C13 9.2 11 8.96875 11 11 L5 11 C5 9.03125 3 9.2 3 5.2 C3 2.991 5.23878906 1 8 1 C10.76125 1 13 " +
    "2.99103125 13 5.2 Z"

private const val abstractSides =
    "M3 3.1055 C1.764 4.3685 1 6.0935 1 8.0005 1 9.9065 1.764 11.6315 3 12.8945 L3 3.1055 z M13 3.1055 L13 " +
    "12.8945 C14.236 11.6315 15 9.9065 15 8.0005 15 6.0935 14.236 4.3675 13 3.1055"

private const val objectCircle =
    "M15 8 C15 11.866 11.866 15 8 15 C4.134 15 1 11.866 1 8 C1 4.134 4.134 1 8 1 C11.866 1 15 4.134 15 8"

private const val fileBadge =
    "M1 16 16 16 16 9 1 9 Z"

private const val fileFold =
    "M7 1 3 5 7 5 Z"

private const val fileBody =
    "M8 1 8 6 3 6 3 8 13 8 13 1 Z"

internal object GalleryArt {
    private val copy = GalleryArtwork(
        "Copy", 16,
        layer(GalleryInk.ActionGrey, "M11 3 L4 3 L4 11 L2 11 L2 1 L11 1 L11 3 Z"),
        layer(
            GalleryInk.ActionGrey,
            "M5 4 L14 4 L14 14 L5 14 L5 4 Z M7 6 L7 7 L12 7 L12 6 L7 6 Z M7 10 L7 11 L12 11 L12 10 L7 10 Z M7 8 L7 9 L12 " +
                "9 L12 8 L7 8 Z",
        ),
    )

    private val colors = GalleryArtwork(
        "Colors", 16,
        layer(GalleryInk.ActionGreen, "M2 2 H7.5 V7.5 H2 Z"),
        layer(GalleryInk.ActionYellow, "M8.5 2 H14 V7.5 H8.5 Z"),
        layer(GalleryInk.ActionBlue, "M2 8.5 H7.5 V14 H2 Z"),
        layer(GalleryInk.ActionRed, "M8.5 8.5 H14 V14 H8.5 Z"),
    )

    private val execute = GalleryArtwork(
        "Execute", 16,
        layer(GalleryInk.ActionGreen, "M4 2 14 8 4 14 Z"),
    )

    private val suspend = GalleryArtwork(
        "Suspend", 16,
        layer(GalleryInk.ActionRed, "M3 3 H13 V13 H3 Z"),
    )

    private val intentionBulb = GalleryArtwork(
        "Intention bulb", 16,
        layer(GalleryInk.ActionGrey, bulbBand),
        layer(GalleryInk.ActionGrey, bulbBase),
        layer(GalleryInk.ActionYellow, bulbGlass),
    )

    private val quickfixOffBulb = GalleryArtwork(
        "Quick fix bulb", 16,
        layer(GalleryInk.ActionGrey, bulbBand),
        layer(GalleryInk.ActionGrey, bulbBase),
        layer(GalleryInk.ActionBlue, bulbGlass),
    )

    private val abstractClass = GalleryArtwork(
        "Abstract class", 16,
        layer(GalleryInk.ObjectGrey, abstractSides, 0.8f),
        layer(GalleryInk.ObjectBlue, objectCircle, 0.6f, masked = true),
        layer(
            GalleryInk.ObjectBlackText,
            "M10 9.28253174 C9.53 9.74153174 9.028 9.978 8.1 10 C7.061 10.022 6 9.2794 6 8.0004 C6 6.7124 6.971 6 8.1 6 " +
                "C8.94833171 6 9.54833171 6.18475342 9.9 6.55426025 L10.5162 5.836730957 C9.8293999 5.270175195 9.28826904 " +
                "5.0004 8.0982 5.0004 C6.3402 5.0004 5.0002 6.3584 5.0002 8.0004 C5.0002 9.6824 6.3642 11.0004 8.0022 11.0004 " +
                "C9.29284668 11.0004 10.0232 10.5934 10.6162 9.9814 C10.2054 9.51548783 10 9.28253174 10 9.28253174 Z",
            0.7f, masked = true,
        ),
    )

    private val abstractMethod = GalleryArtwork(
        "Abstract method", 16,
        layer(GalleryInk.ObjectGrey, abstractSides, 0.8f),
        layer(GalleryInk.ObjectPink, objectCircle, 0.6f, masked = true),
        layer(
            GalleryInk.ObjectBlackText,
            "M11.9922 8 C11.9912 7.251 11.63513184 6.0003 9.98162842 6.0003 C9.11224365 6.0003 8.6576 6.502 8.5986 6.6 " +
                "C8.28363037 6.194116211 7.94411621 6.0003 7.1 6.0003 C6.63194173 6.0003 6.26527507 6.0999436667 6 6.299231 " +
                "L6 6.0003 L5 6.0003 L5 11.0003 L6 11.0003 C5.966666667 9.1563 5.966666667 8.1562 6 8 C6.05 7.7657 6.05 7 7 7 " +
                "C7.95 7 7.999 7.537 8 8 L8 11.0003 L9 11.0003 L9 8 C9 7.686 8.95911952 7 9.98162842 7 C11.00413731 7 " +
                "11.00413731 7.73961181 11.00469971 8 C11.00469971 8.79041884 11.00469971 9.38323296 11.00469971 9.77844238 " +
                "C11.00469971 10.0499663 11.00469971 10.45725217 11.00469971 11.0003 L11.9972 11.0003 L11.9922 8 Z",
            0.7f, masked = true,
        ),
    )

    private val annotationtype = GalleryArtwork(
        "Annotation type", 16,
        layer(GalleryInk.ObjectGreen, objectCircle, 0.6f),
        layer(
            GalleryInk.ObjectBlackText,
            "M7.6281 6.7611 C7.4731 6.8511 7.3451 6.9741 7.2461 7.1241 C7.1511 7.2721 7.0811 7.4411 7.0391 7.6261 C6.9971 " +
                "7.8091 6.9761 7.9961 6.9761 8.1841 C6.9761 8.5861 7.0491 8.8721 7.1971 9.0581 C7.3491 9.2481 7.5541 9.3451 " +
                "7.8051 9.3451 C7.9701 9.3451 8.1151 9.3071 8.2371 9.2311 C8.3571 9.1581 8.4571 9.0531 8.5331 8.9201 C8.6061 " +
                "8.7931 8.6631 8.6401 8.7011 8.4641 C8.7391 8.2941 8.7641 8.1011 8.7731 7.8931 L8.8421 6.6991 L8.8001 6.6891 " +
                "C8.6851 6.6621 8.5981 6.6481 8.5001 6.6371 C8.4021 6.6271 8.3041 6.6221 8.2021 6.6221 C7.9781 6.6221 7.7861 " +
                "6.6681 7.6281 6.7611 Z M4.0021 8.0006 C4.0021 4.0011 7.66741943 4.0011 8.3161 4.0011 C8.65105644 4.0011 " +
                "12.0001 4.0864290039 12.0001 7.5571 C12.0001 10.0091 10.4751 10 10.1701 10 C9.67331784 9.97 9.31431784 " +
                "9.7737 9.0931 9.4111 C8.68260397 9.8037 8.28127064 10 7.8891 10 C7.0796519 10 6.0001 9.9211 6.0001 8.0001 " +
                "C6.0001 6.32043457 7.45593262 6.0001 8.0001 6.0001 C8.1531 6.0001 9.7451 6.0551 9.8241 6.0791 L9.7441 8.1881 " +
                "C9.6361 8.89276667 9.7991 9.2451 10.2331 9.2451 C10.95605469 9.2451 11.0601 7.7831 11.0601 7.5471 C11.0601 " +
                "4.907409668 8.7081 4.7451 8.3161 4.7451 C7.7711 4.7451 4.94354248 4.850891113 4.94354248 8.0006 C4.94354248 " +
                "8.58402311 4.94354248 11.2461 7.8891 11.2461 C8.0901 11.2461 9.7441 11.04302979 10.1621 10.8281 L10.1621 " +
                "11.5781 C9.8551 11.7031 9.0931 12.0001 7.8981 12.0001 C7.15576172 12.0001 4.0021 12.0001 4.0021 8.0006 Z",
            0.7f,
        ),
    )

    private val css = GalleryArtwork(
        "CSS", 16,
        layer(GalleryInk.ObjectGrey, "M7 1 L3 5 H7 V1 Z", 0.8f),
        layer(GalleryInk.ObjectGrey, "M8 1 V6 H3 V8 H13 V1 H8 Z", 0.8f),
        layer(GalleryInk.ObjectPink, "M1 16 H16 V9 H1 V16 Z", 0.6f),
        layer(
            GalleryInk.ObjectBlackText,
            "M2 12.501 C2 11 2.931 10 4.256 10 C5.20239 10 5.55 10.311 5.969 10.753 L5.4267 11.4271 C5.0767 11.0681 4.75 " +
                "11 4.25 11 C3.418 11 3 11.7379 3 12.487 C3 13.2361 3.412 14 4.25 14 C4.787 14 5.0517 13.8934 5.4267 13.5064 " +
                "L6 14.144 C5.544 14.669 5.19733 15 4.225 15 C2.949 15 2 14.002 2 12.501 Z",
            0.7f,
        ),
        layer(
            GalleryInk.ObjectBlackText,
            "M7.97277 11.5015 C7.97277 11.1331 8.284 11 8.845 11 C8.853 11 10 11 10 11 V10 C10 10 8.894 10 8.86 10 C7.778 " +
                "10 7 10.4592 7 11.45 C7 12.3145 7.41956 12.6905 8.47125 12.9161 C9.24159 13.0813 9.49616 13.2286 9.49616 " +
                "13.548 C9.49616 13.8674 9.13843 14 8.47125 14 C8.45525 14 7.3 14 7.3 14 V15 C7.3 15 8.46325 15 8.47125 15 " +
                "C10.5 15 10.5 14 10.5 13.548 C10.5 12.9161 10.0203 12.4207 9.15869 12.1469 C8.29712 11.873 7.97277 11.87 " +
                "7.97277 11.5015 Z",
            0.7f,
        ),
        layer(
            GalleryInk.ObjectBlackText,
            "M11.9728 11.5015 C11.9728 11.1331 12.284 11 12.845 11 C12.853 11 14 11 14 11 V10 C14 10 12.894 10 12.86 10 " +
                "C11.778 10 11 10.4592 11 11.45 C11 12.3145 11.4196 12.6905 12.4713 12.9161 C13.2416 13.0813 13.4962 13.2286 " +
                "13.4962 13.548 C13.4962 13.8674 13.1384 14 12.4713 14 C12.4553 14 11.3 14 11.3 14 V15 C11.3 15 12.4633 15 " +
                "12.4713 15 C14.5 15 14.5 14 14.5 13.548 C14.5 12.9161 14.0203 12.4207 13.1587 12.1469 C12.2971 11.873 " +
                "11.9728 11.87 11.9728 11.5015 Z",
            0.7f,
        ),
    )

    private val javaScript = GalleryArtwork(
        "JavaScript", 16,
        layer(GalleryInk.ObjectYellow, fileBadge, 0.7f),
        layer(GalleryInk.ObjectGrey, fileFold, 0.8f),
        layer(GalleryInk.ObjectGrey, fileBody, 0.8f),
        layer(
            GalleryInk.ObjectBlackText,
            "M2.39509277 13.58770752 C2.62440186 13.83789062 2.83782861 14 3.28682861 14 C3.81318359 14 4 13.58770752 4 " +
                "13.29760742 L4 10 L5 10 L5 13.58770752 C5 14.31964111 4.32670898 15 3.45 15 C2.629 15 2.15 14.76264111 1.8 " +
                "14.31964111 L2.39509277 13.58770752 Z",
            0.7f,
        ),
        layer(
            GalleryInk.ObjectBlackText,
            "M6.972767969 11.50152588 C6.972767969 11.13305664 7.284 11 7.845 11 C7.85033333 11 8.23533333 11 9 11 L9 10 " +
                "C8.26266667 10 7.88266667 10 7.86 10 C6.778 10 6 10.45916748 6 11.45 C6 12.31452637 6.419555664 12.69049072 " +
                "7.47125244 12.91607666 C8.24158869 13.08131157 8.496155 13.22862939 8.496155 13.548 C8.496155 13.86737061 " +
                "8.13842773 14 7.47125244 14 C7.46058577 14 7.07016829 14 6.3 14 L6.3 15 C7.07550163 15 7.46591911 15 " +
                "7.47125244 15 C9.5 15 9.5 14 9.5 13.548 C9.5 12.91607666 9.02026367 12.42071533 8.15869141 12.14685059 " +
                "C7.29711914 11.87298584 6.972767969 11.86999512 6.972767969 11.50152588 Z",
            0.7f,
        ),
    )

    private val xhtml = GalleryArtwork(
        "XHTML", 16,
        layer(GalleryInk.ObjectRed, fileBadge, 0.7f),
        layer(GalleryInk.ObjectGrey, fileFold, 0.8f),
        layer(GalleryInk.ObjectGrey, fileBody, 0.8f),
        layer(
            GalleryInk.ObjectBlackText,
            "M3 10 4 10 4 12 6 12 6 10 7 10 7 15 6 15 6 13 4 13 4 15 3 15 Z",
            0.7f,
        ),
    )

    private val errorDialog = GalleryArtwork(
        "Error dialog", 32,
        layer(
            GalleryInk.ActionRed,
            "M16 30 C8.2680135 30 2 23.7319865 2 16 C2 8.2680135 8.2680135 2 16 2 C23.7319865 2 30 8.2680135 30 16 C30 " +
                "23.7319865 23.7319865 30 16 30 Z M14 7 L14 18 L18 18 L18 7 L14 7 Z M14 21 L14 25 L18 25 L18 21 L14 21 Z",
        ),
    )

    val informationDialog = GalleryArtwork(
        "Information dialog", 32,
        layer(
            GalleryInk.ActionBlue,
            "M16 2 C23.7319865 2 30 8.2680135 30 16 C30 23.7319865 23.7319865 30 16 30 C8.2680135 30 2 23.7319865 2 16 C2 " +
                "8.2680135 8.2680135 2 16 2 Z M18 25 L18 14 L14 14 L14 25 L18 25 Z M18 11 L18 7 L14 7 L14 11 L18 11 Z",
        ),
    )

    private val warningDialog = GalleryArtwork(
        "Warning dialog", 32,
        layer(
            GalleryInk.ActionYellow,
            "M16 2 L31 28 L1 28 L16 2 Z M18 25 L18 21 L14 21 L14 25 L18 25 Z M18 18 L18 10 L14 10 L14 18 L18 18 Z",
        ),
    )

    // ExtrasPanel adds annotationtype.svg twice in succession.
    val icons = listOf(
        copy, colors, execute, suspend, intentionBulb, quickfixOffBulb,
        abstractClass, abstractMethod, annotationtype, annotationtype, css, javaScript, xhtml,
        errorDialog, informationDialog, warningDialog,
    )
}
