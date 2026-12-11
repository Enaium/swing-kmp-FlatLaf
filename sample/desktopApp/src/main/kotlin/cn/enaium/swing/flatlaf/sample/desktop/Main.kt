package cn.enaium.swing.flatlaf.sample.desktop

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import cn.enaium.swing.flatlaf.sample.App

fun main() = application {
    val state = rememberWindowState(size = DpSize(1380.dp, 900.dp))
    Window(
        onCloseRequest = ::exitApplication,
        title = "FlatLaf Demo — Swing KMP",
        state = state,
    ) {
        App(onClose = ::exitApplication)
    }
}
