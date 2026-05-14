package com.example.shale_nammapride.models

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "", // "Admin" or "Parent"
    val schoolName: String? = null,
    val headmasterName: String? = null,
    val contactInfo: String? = null,
    val address: String? = null,
    val childName: String? = null,
    val village: String? = null
)
