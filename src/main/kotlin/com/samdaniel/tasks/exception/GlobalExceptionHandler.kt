package com.samdaniel.tasks.exception

import com.samdaniel.tasks.exception.tasks.TaskNotFoundException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(TaskNotFoundException::class)
    fun onTaskNotFoundException(e: TaskNotFoundException) = mapOf(
        "error_code" to "TASK_NOT_FOUND",
        "message" to e.message
    )
}