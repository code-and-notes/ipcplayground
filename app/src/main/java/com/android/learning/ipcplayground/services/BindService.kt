package com.android.learning.ipcplayground.services

import android.app.Service
import android.content.Intent
import android.content.ServiceConnection
import android.os.Binder
import android.os.IBinder
import android.util.Log
import com.android.learning.ipcplayground.utilites.BindServiceEnum

class BindService: Service() {

    private val tag = BindServiceEnum.TAG.value

    private val iBinder : IBinder = LocalBinder()

    override fun onCreate() {
        Log.w(tag,"OnCreate Called")
        super.onCreate()
    }

    override fun onBind(p0: Intent?): IBinder? {
        Log.w(tag,"OnBind Called")
        val data = p0?.extras?.getString(BindServiceEnum.KEY1.value)
        Log.w(tag,"Data received is $data")
        Log.w(tag,"Data is validated : ${data == BindServiceEnum.VALUE1.value}")
        return iBinder
    }

    override fun unbindService(conn: ServiceConnection) {
        Log.w(tag,"UnBind Service is called")
        super.unbindService(conn)
    }

    fun getRandomInt():Int{
        return (1..100).random()
    }

    inner class LocalBinder : Binder() {

        fun getService(): BindService = this@BindService
    }

}