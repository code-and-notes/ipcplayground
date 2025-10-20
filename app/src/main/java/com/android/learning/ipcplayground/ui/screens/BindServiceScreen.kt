package com.android.learning.ipcplayground.ui.screens


import android.app.AlertDialog
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.Color
import android.os.IBinder
import android.telecom.Connection
import androidx.activity.compose.BackHandler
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
import com.android.learning.ipcplayground.services.NormalService
import com.android.learning.ipcplayground.ui.ScreenState
import com.android.learning.ipcplayground.utilites.BindServiceEnum
import com.android.learning.ipcplayground.utilites.NormalServiceEnum

@Composable
fun BindServiceScreen(
    modifier: Modifier = Modifier,
    backClick: () -> Unit
) {
    val context = LocalContext.current
    var isBound by remember { mutableStateOf(false) }
    var service: BindService? by remember { mutableStateOf(null) }
    var intent: Intent? = null
    var intFromService: Int by remember { mutableIntStateOf(1) }
    val connection: ServiceConnection = remember {
        object : ServiceConnection {
            override fun onServiceConnected(
                p0: ComponentName?,
                p1: IBinder?
            ) {
                isBound = true
                val binder = p1 as BindService.LocalBinder
                service = binder.getService()

            }

            override fun onServiceDisconnected(p0: ComponentName?) {
                isBound = false
                service = null
            }

        }
    }
    Column(
        modifier = modifier
            .padding(5.dp)
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text("This is Bind Service Screen")

        Button(onClick = {
            intent = Intent(context, BindService::class.java)
            intent?.putExtra(BindServiceEnum.KEY1.name, BindServiceEnum.VALUE1.name)
            context.bindService(intent!!, connection, Context.BIND_AUTO_CREATE)

        }) {
            Text("Bind the service service through Package name")
        }
        Text("Service Bound $isBound")
        Button(onClick = {
            intFromService = service?.getRandomInt() ?: -1
        }) {
            Text("Get random int using service")
        }
        Text(text = "Int from Service:  $intFromService")
        Button(onClick = {
            try {
                intent = Intent("com.android.learning.ipcplayground.BINDSERVICE_ACTION")
                intent.putExtra(NormalServiceEnum.KEY1.name, NormalServiceEnum.VALUE1.name)
                context.bindService(intent, connection, Context.BIND_AUTO_CREATE)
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
            if(isBound) {
                context.unbindService(connection)
                isBound = false
                service = null
            }
        }) {
            Text("UnBind the Service")
        }

    }
    BackHandler {
        backClick()
    }
}
