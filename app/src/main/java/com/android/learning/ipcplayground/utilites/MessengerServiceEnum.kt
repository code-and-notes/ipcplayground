package com.android.learning.ipcplayground.utilites

enum class MessengerServiceEnum(val value: String,val intValue:Int = -1 ) {

    TAG("Messenger Service",0),
    KEY1("key1",0),
    VALUE1("Value1",0),
    KEY2("key2",1),
    VAlUE2("value2",1),
    CLIENT_MESSAGE_KEY("client_message_key"),
    CLIENT_MESSAGE_VALUE("client message value is this"),
    SERVICE_MESSAGE_KEY("service_message_key"),
    SERVICE_MESSAGE_VALUE("service message value is this")



}