package com.samdaniel.tasks.dto

data class TaskDto(
    val id: Long,
    val task: String,
    val assignee: String
)