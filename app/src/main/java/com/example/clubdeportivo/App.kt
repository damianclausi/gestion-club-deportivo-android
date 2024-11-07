package com.example.clubdeportivo

import android.app.Application

class App : Application() {
    companion object {
        var isAdmin: Boolean = false
    }
}
