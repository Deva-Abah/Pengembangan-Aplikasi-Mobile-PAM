package com.example.pertemuan4

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform