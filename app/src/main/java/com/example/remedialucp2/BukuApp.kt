package com.example.remedialucp2

import android.app.Application
import com.example.remedialucp2.repositori.ContainerApp

class BukuApp : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerApp(this)
    }
}