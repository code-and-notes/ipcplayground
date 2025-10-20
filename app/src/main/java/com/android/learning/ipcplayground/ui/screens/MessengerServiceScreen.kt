package com.android.learning.ipcplayground.ui.screens



import android.app.AlertDialog
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.telecom.Connection
import android.util.Log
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
import com.android.learning.ipcplayground.services.MessengerService
import com.android.learning.ipcplayground.services.NormalService
import com.android.learning.ipcplayground.ui.ScreenState
import com.android.learning.ipcplayground.utilites.BindServiceEnum
import com.android.learning.ipcplayground.utilites.MessengerServiceEnum
import com.android.learning.ipcplayground.utilites.NormalServiceEnum

@Composable
fun MessengerServiceScreen(
    modifier: Modifier = Modifier,
    backClick: () -> Unit
) {
    val tag = "Messenger service screen"
    val context = LocalContext.current
    var isBound by remember { mutableStateOf(false) }
    val handlerClient  = object : Handler(Looper.getMainLooper()){
        override fun handleMessage(msg: Message) {
            when(msg.what){
                MessengerServiceEnum.KEY2.intValue ->{
                    val data = msg.data.getString(MessengerServiceEnum.SERVICE_MESSAGE_KEY.value)
                    Log.w(tag,"This is $data")
                    Log.w(tag,"Data is Valid ? : ${data == MessengerServiceEnum.SERVICE_MESSAGE_VALUE.value}")
                }
            }
            super.handleMessage(msg)
        }
    }
    var messengerClient : Messenger by remember { mutableStateOf(Messenger(handlerClient)) }
    var messengerService: Messenger? by remember { mutableStateOf(null) }
    var intent: Intent? = null
    var intFromService: Int by remember { mutableIntStateOf(1) }
    val connection: ServiceConnection = remember {
        object : ServiceConnection {
            override fun onServiceConnected(
                p0: ComponentName?,
                p1: IBinder?
            ) {
                isBound = true
                messengerService = Messenger(p1)

            }

            override fun onServiceDisconnected(p0: ComponentName?) {
                isBound = false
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
            intent = Intent(context, MessengerService::class.java)
            intent?.putExtra(MessengerServiceEnum.KEY1.value, MessengerServiceEnum.VALUE1.value)
            context.bindService(intent!!, connection, Context.BIND_AUTO_CREATE)

        }) {
            Text("Bind the service service through Package name")
        }
        Text("Service Bound $isBound")
        Button(onClick = {
            try {
                intent = Intent("com.android.learning.ipcplayground.MESSENGER_ACTION")
                intent.putExtra(MessengerServiceEnum.KEY1.value, MessengerServiceEnum.VALUE1.value)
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
                val message = Message.obtain(null, MessengerServiceEnum.KEY1.intValue)
                val bundle = Bundle()
                bundle.putString(MessengerServiceEnum.CLIENT_MESSAGE_KEY.value, MessengerServiceEnum.CLIENT_MESSAGE_VALUE.value)
                message.data = bundle
                message.replyTo = messengerClient
                messengerService?.send(message)
            }
        }) {
            Text("Send a message to messenger service")
        }

        Button(onClick = {
            if(isBound) {
                context.unbindService(connection)
                isBound = false
            }
        }) {
            Text("UnBind the Service")
        }

    }
    BackHandler {
        backClick()
    }
}
