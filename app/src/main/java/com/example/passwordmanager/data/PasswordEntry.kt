package com.example.passwordmanager.data

import java.util.UUID

data class PasswordEntry(
    val id: String = UUID.randomUUID().toString(),
    val site: String,
    val login: String,
    val password: String
)