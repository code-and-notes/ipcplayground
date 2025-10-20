package com.android.learning.ipcplayground.services

import android.R.attr.tag
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import com.android.learning.ipcplayground.utilites.NormalServiceEnum


class NormalService: Service() {

    private val tag = NormalServiceEnum.TAG.value

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        Log.w(tag,"Normal Service in onStartCommand")
        Log.w(tag,"Normal Service invoked through action - ${intent?.action!=null}")
        val data = intent?.extras?.getString(NormalServiceEnum.KEY1.value)
        Log.w(tag,"Normal service is validated - ${data== NormalServiceEnum.VALUE1.value}")
        Log.w(tag,"Normal service data - ${data}")
        Log.w(tag,"Doing something with the data")
        return START_STICKY
    }

    override fun onCreate() {
        Log.w(tag,"Normal Service in onCreate")
        super.onCreate()
    }

    override fun onDestroy() {
        Log.w(tag,"Normal Service in onDestroy")
        super.onDestroy()
    }
}