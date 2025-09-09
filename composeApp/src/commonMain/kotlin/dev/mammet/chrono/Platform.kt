package dev.mammet.chrono

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform