package com.android.learning.ipcplayground.ui.viewmodels

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.android.learning.ipcplayground.ui.ScreenState

class MainViewModel: ViewModel() {

    var screenState : MutableState<ScreenState> = mutableStateOf(ScreenState.Home)

}