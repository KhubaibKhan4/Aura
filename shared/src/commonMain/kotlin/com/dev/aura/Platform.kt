package com.dev.aura

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform