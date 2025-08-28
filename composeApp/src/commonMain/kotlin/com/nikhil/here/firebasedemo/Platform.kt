package com.nikhil.here.firebasedemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform