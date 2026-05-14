package com.example.shale_nammapride.models

data class Announcement(
    val id: String = "",
    val title: String = "",
    val message: String = "",
    val date: String = "",
    val type: String = "", // "Holiday", "Event", "Exam", etc.
    val timestamp: Long = 0
)
