package org.testclass.proyect01

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform