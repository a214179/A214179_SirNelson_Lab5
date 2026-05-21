package com.example.A214179_Nelson_Lab5.data

import kotlinx.coroutines.flow.Flow

class OrderRepository(
    private val orderDao: OrderDao
) {

    val allOrders: Flow<List<OrderEntity>> =
        orderDao.getAllOrders()

    suspend fun insertOrder(order: OrderEntity) {
        orderDao.insertOrder(order)
    }
}