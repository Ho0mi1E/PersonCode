package com.example.my_lifecoding.di

import com.example.my_lifecoding.MainActivity
import com.example.my_lifecoding.data.di.PersonDataLayerModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [PersonDataLayerModule::class])
interface AppComponent {
    fun inject(target: MainActivity)
}