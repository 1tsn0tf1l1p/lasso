package com.filipcobanin.lasso

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform