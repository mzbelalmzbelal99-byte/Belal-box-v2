// Belal Aurora icon pack (2.4.0): one 24 dp grid, 1.8 stroke, round caps and joins.
// Original vectors for the app chrome, composer, drawer and settings.
package ai.belalbox.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

private fun strokeIcon(
    name: String,
    autoMirror: Boolean = false,
    stroke: Float = 1.8f,
    draw: PathBuilder.() -> Unit,
): ImageVector = ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f, autoMirror = autoMirror).apply {
    path(
        stroke = SolidColor(Color.Black),
        strokeLineWidth = stroke,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
    ) { draw() }
}.build()

private fun fillIcon(name: String, draw: PathBuilder.() -> Unit): ImageVector =
    ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f).apply {
        path(fill = SolidColor(Color.Black)) { draw() }
    }.build()

private fun PathBuilder.ring(x: Float, y: Float, r: Float) {
    val d = r * .552285f
    moveTo(x + r, y)
    curveTo(x + r, y + d, x + d, y + r, x, y + r)
    curveTo(x - d, y + r, x - r, y + d, x - r, y)
    curveTo(x - r, y - d, x - d, y - r, x, y - r)
    curveTo(x + d, y - r, x + r, y - d, x + r, y)
    close()
}

private fun PathBuilder.box(x: Float, y: Float, w: Float, h: Float, r: Float) {
    val right = x + w
    val bottom = y + h
    moveTo(x + r, y)
    horizontalLineTo(right - r)
    quadTo(right, y, right, y + r)
    verticalLineTo(bottom - r)
    quadTo(right, bottom, right - r, bottom)
    horizontalLineTo(x + r)
    quadTo(x, bottom, x, bottom - r)
    verticalLineTo(y + r)
    quadTo(x, y, x + r, y)
    close()
}

internal object BelalIcons {
    val Menu = strokeIcon("BelalMenu") {
        moveTo(4f, 7f); horizontalLineTo(20f)
        moveTo(4f, 12f); horizontalLineTo(15.5f)
        moveTo(4f, 17f); horizontalLineTo(20f)
    }

    val Compose = strokeIcon("BelalCompose") {
        moveTo(6f, 4.5f)
        horizontalLineTo(14f)
        quadTo(18f, 4.5f, 18f, 8.5f)
        verticalLineTo(12f)
        quadTo(18f, 16f, 14f, 16f)
        horizontalLineTo(9f)
        lineTo(4f, 19.5f)
        verticalLineTo(8.5f)
        quadTo(4f, 4.5f, 6f, 4.5f)
        close()
        moveTo(11f, 7.7f); verticalLineTo(13.3f)
        moveTo(8.2f, 10.5f); horizontalLineTo(13.8f)
    }

    val More = fillIcon("BelalMore") {
        dot(5f, 12f, 1.7f)
        dot(12f, 12f, 1.7f)
        dot(19f, 12f, 1.7f)
    }

    val Search = strokeIcon("BelalSearch") {
        ring(11f, 11f, 6.6f)
        moveTo(15.8f, 15.8f); lineTo(20.4f, 20.4f)
    }

    val Sliders = strokeIcon("BelalSliders") {
        moveTo(4f, 7f); horizontalLineTo(7.5f)
        ring(10f, 7f, 2.3f)
        moveTo(12.3f, 7f); horizontalLineTo(20f)
        moveTo(4f, 12f); horizontalLineTo(12.5f)
        ring(15f, 12f, 2.3f)
        moveTo(17.3f, 12f); horizontalLineTo(20f)
        moveTo(4f, 17f); horizontalLineTo(8.5f)
        ring(11f, 17f, 2.3f)
        moveTo(13.3f, 17f); horizontalLineTo(20f)
    }

    val ChevronRight = strokeIcon("BelalChevronRight", autoMirror = true) {
        moveTo(9f, 5f); lineTo(16f, 12f); lineTo(9f, 19f)
    }
    val ChevronDown = strokeIcon("BelalChevronDown") {
        moveTo(5f, 9f); lineTo(12f, 16f); lineTo(19f, 9f)
    }
    val ChevronLeft = strokeIcon("BelalChevronLeft", autoMirror = true) {
        moveTo(15f, 5f); lineTo(8f, 12f); lineTo(15f, 19f)
    }

    val Close = strokeIcon("BelalClose") {
        moveTo(6f, 6f); lineTo(18f, 18f)
        moveTo(18f, 6f); lineTo(6f, 18f)
    }

    val Plus = strokeIcon("BelalPlus") {
        moveTo(12f, 5f); verticalLineTo(19f)
        moveTo(5f, 12f); horizontalLineTo(19f)
    }

    val Minus = strokeIcon("BelalMinus") {
        moveTo(5f, 12f); horizontalLineTo(19f)
    }

    val Check = strokeIcon("BelalCheck") {
        moveTo(4.5f, 12.5f); lineTo(9.5f, 17.5f); lineTo(19.5f, 6.5f)
    }

    val Copy = strokeIcon("BelalCopy") {
        box(8.5f, 8.5f, 11.5f, 11.5f, 2.6f)
        moveTo(16f, 8.5f)
        verticalLineTo(6.5f)
        quadTo(16f, 4f, 13.5f, 4f)
        horizontalLineTo(6.5f)
        quadTo(4f, 4f, 4f, 6.5f)
        verticalLineTo(13.5f)
        quadTo(4f, 16f, 6.5f, 16f)
        horizontalLineTo(8.5f)
    }

    val Send = strokeIcon("BelalSend") {
        moveTo(12f, 19f); verticalLineTo(5f)
        moveTo(6f, 11f); lineTo(12f, 5f); lineTo(18f, 11f)
    }

    val Stop = fillIcon("BelalStop") {
        box(6.5f, 6.5f, 11f, 11f, 3.2f)
    }

    val Mic = strokeIcon("BelalMic") {
        box(9f, 2.8f, 6f, 11.2f, 3f)
        moveTo(5.5f, 11f)
        verticalLineTo(12.2f)
        curveTo(5.5f, 15.9f, 8.4f, 18.4f, 12f, 18.4f)
        curveTo(15.6f, 18.4f, 18.5f, 15.9f, 18.5f, 12.2f)
        verticalLineTo(11f)
        moveTo(12f, 18.4f); verticalLineTo(21.4f)
        moveTo(8.5f, 21.4f); horizontalLineTo(15.5f)
    }

    val Attach = strokeIcon("BelalAttach") {
        moveTo(19f, 11.5f)
        lineTo(10.6f, 19.9f)
        curveTo(6.6f, 23.9f, 1.6f, 18.9f, 5.6f, 14.9f)
        lineTo(15f, 5.5f)
        curveTo(18f, 2.5f, 22.4f, 6.9f, 19.4f, 9.9f)
        lineTo(10f, 19.3f)
        curveTo(8f, 21.3f, 5f, 18.3f, 7f, 16.3f)
        lineTo(14.5f, 8.8f)
    }

    val Globe = strokeIcon("BelalGlobe") {
        ring(12f, 12f, 9f)
        moveTo(12f, 3f)
        curveTo(8.2f, 7f, 8.2f, 17f, 12f, 21f)
        moveTo(12f, 3f)
        curveTo(15.8f, 7f, 15.8f, 17f, 12f, 21f)
        moveTo(3.2f, 12f); horizontalLineTo(20.8f)
    }

    val Folder = strokeIcon("BelalFolder") {
        moveTo(3f, 7f)
        quadTo(3f, 4.5f, 5.5f, 4.5f)
        horizontalLineTo(10f)
        lineTo(12.3f, 7f)
        horizontalLineTo(18.5f)
        quadTo(21f, 7f, 21f, 9.5f)
        verticalLineTo(17f)
        quadTo(21f, 19.5f, 18.5f, 19.5f)
        horizontalLineTo(5.5f)
        quadTo(3f, 19.5f, 3f, 17f)
        close()
    }

    val Terminal = strokeIcon("BelalTerminal") {
        box(2.5f, 4f, 19f, 16f, 3.5f)
        moveTo(7f, 9.5f); lineTo(10.5f, 12.5f); lineTo(7f, 15.5f)
        moveTo(13f, 15.5f); horizontalLineTo(17f)
    }

    val Code = strokeIcon("BelalCode") {
        moveTo(8f, 7f); lineTo(3f, 12f); lineTo(8f, 17f)
        moveTo(16f, 7f); lineTo(21f, 12f); lineTo(16f, 17f)
        moveTo(13.5f, 5.5f); lineTo(10.5f, 18.5f)
    }

    val Note = strokeIcon("BelalNote") {
        box(5f, 3f, 14f, 18f, 3f)
        moveTo(9f, 8f); horizontalLineTo(15f)
        moveTo(9f, 12f); horizontalLineTo(15f)
        moveTo(9f, 16f); horizontalLineTo(12.5f)
    }

    val PlayCircle = strokeIcon("BelalPlayCircle") {
        ring(12f, 12f, 9f)
        moveTo(10f, 8.2f); lineTo(16.2f, 12f); lineTo(10f, 15.8f); close()
    }

    val History = strokeIcon("BelalHistory") {
        ring(12f, 12f, 8.5f)
        moveTo(12f, 7f); verticalLineTo(12.4f); lineTo(15.5f, 14.4f)
    }

    val Sun = strokeIcon("BelalSun") {
        ring(12f, 12f, 4.2f)
        moveTo(12f, 2.5f); verticalLineTo(4.5f)
        moveTo(12f, 19.5f); verticalLineTo(21.5f)
        moveTo(2.5f, 12f); horizontalLineTo(4.5f)
        moveTo(19.5f, 12f); horizontalLineTo(21.5f)
        moveTo(5.3f, 5.3f); lineTo(6.7f, 6.7f)
        moveTo(17.3f, 17.3f); lineTo(18.7f, 18.7f)
        moveTo(18.7f, 5.3f); lineTo(17.3f, 6.7f)
        moveTo(6.7f, 17.3f); lineTo(5.3f, 18.7f)
    }

    val Moon = strokeIcon("BelalMoon") {
        moveTo(19.5f, 14.3f)
        curveTo(18.2f, 15f, 16.7f, 15.4f, 15.1f, 15.4f)
        curveTo(10.3f, 15.4f, 6.4f, 11.5f, 6.4f, 6.7f)
        curveTo(6.4f, 5.9f, 6.5f, 5.1f, 6.7f, 4.3f)
        curveTo(4f, 5.7f, 2.5f, 8.5f, 2.5f, 11.7f)
        curveTo(2.5f, 16.2f, 6.1f, 19.8f, 10.6f, 19.8f)
        curveTo(14.4f, 19.8f, 17.7f, 17.5f, 19.5f, 14.3f)
        close()
    }

    val Bolt = strokeIcon("BelalBolt") {
        moveTo(13f, 2.5f); lineTo(5.5f, 13.5f); horizontalLineTo(11.5f)
        lineTo(10f, 21.5f); lineTo(18.5f, 10.5f); horizontalLineTo(12.5f)
        close()
    }

    val Chart = strokeIcon("BelalChart") {
        moveTo(4f, 20f); horizontalLineTo(20f)
        moveTo(7f, 16f); verticalLineTo(12f)
        moveTo(12f, 16f); verticalLineTo(7f)
        moveTo(17f, 16f); verticalLineTo(4f)
    }

    val Expand = strokeIcon("BelalExpand") {
        moveTo(9f, 4f); horizontalLineTo(4f); verticalLineTo(9f)
        moveTo(15f, 4f); horizontalLineTo(20f); verticalLineTo(9f)
        moveTo(20f, 15f); verticalLineTo(20f); horizontalLineTo(15f)
        moveTo(9f, 20f); horizontalLineTo(4f); verticalLineTo(15f)
    }

    val Collapse = strokeIcon("BelalCollapse") {
        moveTo(4f, 9f); horizontalLineTo(9f); verticalLineTo(4f)
        moveTo(20f, 9f); horizontalLineTo(15f); verticalLineTo(4f)
        moveTo(15f, 20f); verticalLineTo(15f); horizontalLineTo(20f)
        moveTo(9f, 20f); verticalLineTo(15f); horizontalLineTo(4f)
    }

    val Spark = strokeIcon("BelalSpark") {
        moveTo(11f, 2.5f)
        curveTo(11.8f, 7.6f, 16f, 10.4f, 20.5f, 11f)
        curveTo(16f, 11.6f, 11.8f, 14.4f, 11f, 19.5f)
        curveTo(10.2f, 14.4f, 6f, 11.6f, 1.5f, 11f)
        curveTo(6f, 10.4f, 10.2f, 7.6f, 11f, 2.5f)
        close()
        moveTo(18.5f, 14.5f)
        quadTo(19.1f, 17.2f, 21.6f, 17.8f)
        quadTo(19.1f, 18.4f, 18.5f, 21.1f)
        quadTo(17.9f, 18.4f, 15.4f, 17.8f)
        quadTo(17.9f, 17.2f, 18.5f, 14.5f)
        close()
    }

    val Shield = strokeIcon("BelalShield") {
        moveTo(12f, 3f); lineTo(19.5f, 6f); verticalLineTo(11.5f)
        curveTo(19.5f, 16.5f, 16.5f, 20f, 12f, 21.5f)
        curveTo(7.5f, 20f, 4.5f, 16.5f, 4.5f, 11.5f)
        verticalLineTo(6f)
        close()
        moveTo(8.8f, 12f); lineTo(11.2f, 14.4f); lineTo(15.4f, 9.8f)
    }

    val Info = strokeIcon("BelalInfo") {
        ring(12f, 12f, 9.2f)
        moveTo(12f, 11f); verticalLineTo(16.5f)
        moveTo(12f, 7.5f); verticalLineTo(7.8f)
    }

    val Warning = strokeIcon("BelalWarning") {
        moveTo(12f, 3.5f); lineTo(21.5f, 19.5f); horizontalLineTo(2.5f); close()
        moveTo(12f, 9.5f); verticalLineTo(14f)
        moveTo(12f, 17f); verticalLineTo(17.3f)
    }

    val Image = strokeIcon("BelalImage") {
        box(3f, 4f, 18f, 16f, 3.5f)
        ring(8.5f, 9.5f, 1.6f)
        moveTo(3f, 17.5f); lineTo(9f, 12.5f); lineTo(13f, 16f)
        moveTo(11f, 14.5f); lineTo(16.5f, 9.5f); lineTo(21f, 14f)
    }

    val File = strokeIcon("BelalFile") {
        moveTo(6f, 3f); horizontalLineTo(14f); lineTo(19f, 8f)
        verticalLineTo(18f)
        quadTo(19f, 21f, 16f, 21f)
        horizontalLineTo(8f)
        quadTo(5f, 21f, 5f, 18f)
        verticalLineTo(6f)
        quadTo(5f, 3f, 6f, 3f)
        close()
        moveTo(14f, 3f); verticalLineTo(8f); horizontalLineTo(19f)
    }

    val Trash = strokeIcon("BelalTrash") {
        moveTo(4f, 7f); horizontalLineTo(20f)
        moveTo(9f, 7f); verticalLineTo(4.5f); horizontalLineTo(15f); verticalLineTo(7f)
        moveTo(6f, 7f); lineTo(7f, 19f)
        quadTo(7.2f, 21f, 9.2f, 21f)
        horizontalLineTo(14.8f)
        quadTo(16.8f, 21f, 17f, 19f)
        lineTo(18f, 7f)
        moveTo(10f, 11f); verticalLineTo(17f)
        moveTo(14f, 11f); verticalLineTo(17f)
    }

    val Download = strokeIcon("BelalDownload") {
        moveTo(12f, 3f); verticalLineTo(15f)
        moveTo(7f, 10f); lineTo(12f, 15f); lineTo(17f, 10f)
        moveTo(4f, 17f); verticalLineTo(19f)
        quadTo(4f, 21f, 6f, 21f)
        horizontalLineTo(18f)
        quadTo(20f, 21f, 20f, 19f)
        verticalLineTo(17f)
    }

    val Share = strokeIcon("BelalShare") {
        ring(6f, 12f, 2.6f)
        ring(17f, 6f, 2.6f)
        ring(17f, 18f, 2.6f)
        moveTo(8.3f, 10.8f); lineTo(14.7f, 7.2f)
        moveTo(8.3f, 13.2f); lineTo(14.7f, 16.8f)
    }

    val Edit = strokeIcon("BelalEdit") {
        moveTo(4f, 20f); lineTo(4.5f, 16f); lineTo(16f, 4.5f)
        quadTo(17.7f, 2.8f, 19.5f, 4.5f)
        quadTo(21.2f, 6.3f, 19.5f, 8f)
        lineTo(8f, 19.5f)
        close()
        moveTo(14f, 6.5f); lineTo(17.5f, 10f)
    }

    val Lock = strokeIcon("BelalLock") {
        box(5f, 10f, 14f, 10.5f, 3f)
        moveTo(8f, 10f); verticalLineTo(7.5f)
        curveTo(8f, 2.5f, 16f, 2.5f, 16f, 7.5f)
        verticalLineTo(10f)
        moveTo(12f, 14.5f); verticalLineTo(16.5f)
    }

    val Call = strokeIcon("BelalCall") {
        moveTo(4f, 13f); verticalLineTo(11.5f)
        curveTo(4f, 7f, 7.5f, 3.5f, 12f, 3.5f)
        curveTo(16.5f, 3.5f, 20f, 7f, 20f, 11.5f)
        verticalLineTo(13f)
        box(3f, 12f, 4.5f, 7f, 2.2f)
        box(16.5f, 12f, 4.5f, 7f, 2.2f)
        moveTo(19f, 19f)
        curveTo(19f, 21f, 16.5f, 21f, 14.5f, 20.2f)
        lineTo(13f, 19.5f)
    }

    val Voice = strokeIcon("BelalVoice") {
        moveTo(4f, 10f); verticalLineTo(14f)
        moveTo(8f, 6.5f); verticalLineTo(17.5f)
        moveTo(12f, 3.5f); verticalLineTo(20.5f)
        moveTo(16f, 7f); verticalLineTo(17f)
        moveTo(20f, 10f); verticalLineTo(14f)
    }

    val Queue = strokeIcon("BelalQueue") {
        moveTo(4f, 6f); horizontalLineTo(15f)
        moveTo(4f, 11f); horizontalLineTo(12f)
        moveTo(4f, 16f); horizontalLineTo(9f)
        moveTo(18f, 13f); verticalLineTo(21f)
        moveTo(14f, 17f); horizontalLineTo(22f)
    }

    val Home = strokeIcon("BelalHome") {
        moveTo(3.5f, 10.5f); lineTo(12f, 3.5f); lineTo(20.5f, 10.5f)
        moveTo(5.5f, 9f); verticalLineTo(18.5f)
        quadTo(5.5f, 20.5f, 7.5f, 20.5f)
        horizontalLineTo(16.5f)
        quadTo(18.5f, 20.5f, 18.5f, 18.5f)
        verticalLineTo(9f)
        moveTo(10f, 20.5f); verticalLineTo(14.5f); horizontalLineTo(14f); verticalLineTo(20.5f)
    }

    val Pin = strokeIcon("BelalPin") {
        moveTo(12f, 21f)
        curveTo(12f, 21f, 5f, 15.5f, 5f, 9.5f)
        curveTo(5f, 5.5f, 8f, 3f, 12f, 3f)
        curveTo(16f, 3f, 19f, 5.5f, 19f, 9.5f)
        curveTo(19f, 15.5f, 12f, 21f, 12f, 21f)
        close()
        ring(12f, 9.5f, 2.4f)
    }
}

private fun PathBuilder.dot(cx: Float, cy: Float, r: Float) {
    val d = r * .552285f
    moveTo(cx + r, cy)
    curveTo(cx + r, cy + d, cx + d, cy + r, cx, cy + r)
    curveTo(cx - d, cy + r, cx - r, cy + d, cx - r, cy)
    curveTo(cx - r, cy - d, cx - d, cy - r, cx, cy - r)
    curveTo(cx + d, cy - r, cx + r, cy - d, cx + r, cy)
    close()
}
