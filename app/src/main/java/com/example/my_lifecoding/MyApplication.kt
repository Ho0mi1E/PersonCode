package com.example.my_lifecoding

import android.app.Application
import com.example.my_lifecoding.di.AppComponent
import com.example.my_lifecoding.di.DaggerAppComponent

class MyApplication : Application() {
    lateinit var appComponent: AppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.create()
    }
}