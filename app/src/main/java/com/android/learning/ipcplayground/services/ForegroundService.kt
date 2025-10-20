package com.android.learning.ipcplayground.services

import android.R.attr.data
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.android.learning.ipcplayground.utilites.ForegroundServiceEnum

@RequiresApi(Build.VERSION_CODES.O)
class ForegroundService: Service() {

    private val tag = ForegroundServiceEnum.TAG.name

    lateinit var channel: NotificationChannel

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }


    override fun onCreate() {
        Log.w(tag,"onCreate called ")
        val service: NotificationManager = getSystemService(NotificationManager::class.java)
        channel = NotificationChannel(
            ForegroundServiceEnum.CHANNEL_ID.name,
            ForegroundServiceEnum.CHANNEL_NAME.name,
            NotificationManager.IMPORTANCE_LOW
        )
        service.createNotificationChannel(channel)
        super.onCreate()
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.w(tag,"onStartCommand called")
        val data = intent?.extras?.getString(ForegroundServiceEnum.KEY1.name)
        Log.w(tag,"This is data $data")
        Log.w(tag,"Data is valid? : ${data == ForegroundServiceEnum.VALUE1.name}")
        val notification = NotificationCompat.Builder(
            this,
            ForegroundServiceEnum.CHANNEL_ID.name
        )
            .setContentTitle(ForegroundServiceEnum.CHANNEL_NAME.name)
            .setContentText(ForegroundServiceEnum.MESSAGE.name)
            .setSmallIcon(android.R.drawable.star_on)
            .build()
        startForeground(100,notification)
        return START_STICKY
    }

    override fun onDestroy() {
        Log.w(tag,"onDestroy called")
        super.onDestroy()
    }

}