package com.app_uiyy667_hbbsy.tasknest.data

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val priority: String,
    val dueDate: Long,
    val isCompleted: Boolean
)
