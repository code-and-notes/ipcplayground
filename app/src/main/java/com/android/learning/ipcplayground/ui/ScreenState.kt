package com.android.learning.ipcplayground.ui

sealed class ScreenState(val name:String) {
    object Home: ScreenState("Home")
    object Normal: ScreenState("Normal")
    object Bind: ScreenState("Bind")
    object Foreground: ScreenState("Foreground")
    object Messenger: ScreenState("Messenger")
}