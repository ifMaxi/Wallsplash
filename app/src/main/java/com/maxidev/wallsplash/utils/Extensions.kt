package com.maxidev.wallsplash.utils

fun String.capitalize(): String =
    lowercase().replaceFirstChar { it.uppercase() }