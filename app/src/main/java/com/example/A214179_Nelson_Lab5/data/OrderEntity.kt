package com.example.A214179_Nelson_Lab5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val quantity: Int,
    val flavor: String,
    val pickupDate: String,
    val price: String
)