package com.android.learning.ipcplayground.services

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.util.Log
import com.android.learning.ipcplayground.utilites.MessengerServiceEnum

class MessengerService: Service() {


    private val tag = MessengerServiceEnum.TAG.value

    lateinit var messenger: Messenger

    private val handler : Handler = object : Handler(Looper.getMainLooper()) {

        override fun handleMessage(msg: Message) {
            when(msg.what){
                MessengerServiceEnum.KEY1.intValue ->{
                    val data = msg.data.getString(MessengerServiceEnum.CLIENT_MESSAGE_KEY.value)
                    Log.w(tag,"Data from msg $data")
                    Log.w(tag,"Data is valid : ${data == MessengerServiceEnum.CLIENT_MESSAGE_VALUE.value}")
                    val message = Message.obtain(null, MessengerServiceEnum.KEY2.intValue )
                    val bundle = Bundle()
                    bundle.putString(MessengerServiceEnum.SERVICE_MESSAGE_KEY.value,
                        MessengerServiceEnum.SERVICE_MESSAGE_VALUE.value)
                    message.data = bundle
                    msg.replyTo?.send(message)
                    super.handleMessage(msg)
                }
            }


        }
    }

    override fun onCreate() {
        Log.w(tag,"onCreate called")
        messenger = Messenger(handler)
        super.onCreate()
    }


    override fun onBind(p0: Intent?): IBinder? {
        Log.w(tag,"onBind called")
        return messenger.binder
    }

    override fun onDestroy() {
        Log.w(tag,"onDestroy called")
        super.onDestroy()
    }
}