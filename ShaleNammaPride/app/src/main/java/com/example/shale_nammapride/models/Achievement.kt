package com.example.shale_nammapride.models

data class Achievement(
    val id: String = "",
    val studentName: String = "",
    val studentPhotoUrl: String = "",
    val title: String = "",
    val description: String = "",
    val isStudentOfTheWeek: Boolean = false,
    val timestamp: Long = 0
)
