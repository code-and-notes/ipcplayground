package com.android.learning.ipcplayground.ui.screens


import android.app.AlertDialog
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.Color
import android.os.Build
import android.os.IBinder
import android.telecom.Connection
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.currentCompositionLocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.android.learning.ipcplayground.services.BindService
import com.android.learning.ipcplayground.services.ForegroundService
import com.android.learning.ipcplayground.services.NormalService
import com.android.learning.ipcplayground.ui.ScreenState
import com.android.learning.ipcplayground.utilites.BindServiceEnum
import com.android.learning.ipcplayground.utilites.ForegroundServiceEnum
import com.android.learning.ipcplayground.utilites.NormalServiceEnum
import kotlin.jvm.java

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ForegroundServiceScreen(
    modifier: Modifier = Modifier,
    backClick: () -> Unit
) {
    val context = LocalContext.current
    var intent: Intent? = null
    Column(
        modifier = modifier
            .padding(5.dp)
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text("This is Bind Service Screen")

        Button(onClick = {
            intent = Intent(context, ForegroundService::class.java)
            intent?.putExtra(ForegroundServiceEnum.KEY1.value, ForegroundServiceEnum.VALUE1.value)
            context.startForegroundService(intent)

        }) {
            Text("Start the Foreground Service")
        }

        Button(onClick = {
            try {
                intent = Intent("com.android.learning.ipcplayground.FOREGROUND_ACTION")
                intent.putExtra(ForegroundServiceEnum.KEY1.value, ForegroundServiceEnum.VALUE1.value)
                context.startForegroundService(intent)
            } catch (e: Exception) {
                AlertDialog.Builder(context)
                    .setMessage("Implicit intent is restricted")
                    .create()
                    .show()
            }
        }) {
            Text("Bind Service through Actions")
        }
        Button(onClick = {
            context.stopService(intent)
        }) {
            Text("stop the the Service")
        }
    }
    BackHandler {
        backClick()
    }
}
