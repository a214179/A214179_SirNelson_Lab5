package com.example.A214179_Nelson_Lab5.data

import android.content.Context

class AppContainer(context: Context) {

    private val database = OrderDatabase.getDatabase(context)

    val repository = OrderRepository(database.orderDao())
}