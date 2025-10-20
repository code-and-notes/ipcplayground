package com.android.learning.ipcplayground.ui.activities

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import com.android.learning.ipcplayground.services.ForegroundService
import com.android.learning.ipcplayground.ui.ScreenState
import com.android.learning.ipcplayground.ui.screens.BindServiceScreen
import com.android.learning.ipcplayground.ui.screens.ForegroundServiceScreen
import com.android.learning.ipcplayground.ui.screens.HomeScreen
import com.android.learning.ipcplayground.ui.screens.MessengerServiceScreen
import com.android.learning.ipcplayground.ui.screens.NormalServiceScreen
import com.android.learning.ipcplayground.ui.theme.IpcplaygroundTheme
import com.android.learning.ipcplayground.ui.viewmodels.MainViewModel


class MainActivity : ComponentActivity() {

    lateinit var mainViewModel: MainViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mainViewModel = MainViewModel()
        setContent {
            IpcplaygroundTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(20.dp)
                ) { innerPadding ->

                    App(modifier = Modifier.padding(innerPadding),
                        mainViewModel
                    )

                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun App(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel
) {
    val backClick = { mainViewModel.screenState.value =  ScreenState.Home }
    val screenState: ScreenState by remember { mainViewModel.screenState }
    when (screenState){
        is ScreenState.Home -> {
            HomeScreen(modifier,mainViewModel)
        }
        is ScreenState.Bind -> {
            BindServiceScreen(modifier,backClick)
        }
        is ScreenState.Normal -> {
            NormalServiceScreen(modifier,backClick)
        }
        is ScreenState.Messenger -> {
            MessengerServiceScreen(modifier,backClick)
        }
        is ScreenState.Foreground -> {
            ForegroundServiceScreen(modifier,backClick)
        }
    }

}


