package com.samdaniel.tasks.controller

import com.samdaniel.tasks.dto.TaskDto
import com.samdaniel.tasks.service.TaskService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
class TasksController(
    private val taskService: TaskService
) {
    @GetMapping
    fun getAllTasks(): List<TaskDto> {
        return taskService.getAllTasks()
    }

    @PostMapping
    fun createTask(@RequestBody task: TaskDto): TaskDto {
        return taskService.createTask(task)
    }

    @PutMapping
    fun updateTask(@RequestBody task: TaskDto): TaskDto {
        return taskService.updateTask(task)
    }

    @DeleteMapping("/{id}")
    fun deleteTask(@PathVariable("id") id: Long) {
        return taskService.deleteTask(id)
    }
}