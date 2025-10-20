package com.android.learning.ipcplayground.ui.screens

import android.app.AlertDialog
import android.content.Intent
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.android.learning.ipcplayground.services.NormalService
import com.android.learning.ipcplayground.ui.ScreenState
import com.android.learning.ipcplayground.utilites.NormalServiceEnum

@Composable
fun NormalServiceScreen(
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
        Text("This is Normal Service Screen")

        Button(onClick = {
            intent = Intent(context, NormalService::class.java)
            intent?.putExtra(NormalServiceEnum.KEY1.value, NormalServiceEnum.VALUE1.value)
            context.startService(intent)

        }) {
            Text("Start service through Package name")
        }
        Button(onClick = {
            try {
                intent = Intent("com.android.learning.ipcplayground.NORMALSERVICE_ATION")
                intent.putExtra(NormalServiceEnum.KEY1.value, NormalServiceEnum.VALUE1.value)
                context.startService(intent)
            } catch (e: Exception) {
                AlertDialog.Builder(context)
                    .setMessage("Implicit intent is restricted")
                    .create()
                    .show()
            }
        }) {
            Text("Start Service through Actions")
        }
        Button(onClick = {
            intent?.let {
                context.stopService(it)
            }
        }) {
            Text("Stop Service")
        }

    }
    BackHandler {
        backClick()
    }
}
