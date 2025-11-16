package com.app.mymo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform