package com.example.cupcake

import android.app.Application
import com.example.cupcake.data.OrderDatabase
import com.example.cupcake.data.OrderRepository

class CupcakeApplication : Application() {
    // Menggunakan lazy supaya database hanya dibina bila dipanggil pertama kali
    val database: OrderDatabase by lazy { OrderDatabase.getDatabase(this) }
    val repository: OrderRepository by lazy { OrderRepository(database.orderDao()) }
}