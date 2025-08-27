package com.android.tenderskmm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform