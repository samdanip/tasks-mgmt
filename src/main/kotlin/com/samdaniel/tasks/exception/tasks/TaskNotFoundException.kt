package com.samdaniel.tasks.exception.tasks

class TaskNotFoundException(private val id: Long): RuntimeException(
    "Task with id '$id' was not found"
)