package com.android.learning.ipcplayground.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.learning.ipcplayground.ui.ScreenState
import com.android.learning.ipcplayground.ui.viewmodels.MainViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel
){
    Column(modifier = modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Button(onClick = {
            mainViewModel.screenState.value = ScreenState.Normal
        }) {
            Text("Go to Normal Service Screen")
        }

        Button(onClick = {
            mainViewModel.screenState.value = ScreenState.Bind
        }) {
            Text("Go to Bind Service Screen")
        }
        Button(onClick = {
            mainViewModel.screenState.value = ScreenState.Foreground
        }) {
            Text("Go to Foreground Service Screen")
        }
        Button(onClick = {
            mainViewModel.screenState.value = ScreenState.Messenger
        }) {
            Text("Go to Messenger Service Screen")
        }
    }
}