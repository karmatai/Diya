package com.example.dis.model

// com/example/dis/model/User.kt

data class User(
    val id: String,
    val name: String,
    var interests: List<String>,      // Editable interests/tags
    var avatarUrl: String? = null     // Optional extra fields
)
