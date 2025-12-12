package com.samdaniel.tasks.service

import com.samdaniel.tasks.dto.TaskDto
import com.samdaniel.tasks.repository.TaskRepository
import org.springframework.stereotype.Service

@Service
class TaskService (
    private val taskRepository: TaskRepository
) {
    fun getAllTasks(): List<TaskDto> {
        return taskRepository.getAllTasks()
    }

    fun createTask(task: TaskDto): TaskDto {
        return taskRepository.createTask(task)
    }

    fun updateTask(task: TaskDto): TaskDto {
        return taskRepository.updateTask(task)
    }

    fun deleteTask(id: Long) {
        taskRepository.deleteTask(id)
    }
}