package com.samdaniel.tasks.repository

import com.samdaniel.tasks.dto.TaskDto
import com.samdaniel.tasks.exception.tasks.TaskNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Repository
import org.springframework.web.server.ResponseStatusException

@Repository
class TaskRepository {
    private val tasks = mutableListOf<TaskDto>()

    fun getAllTasks(): List<TaskDto> {
        return tasks
    }

    fun createTask(task: TaskDto): TaskDto {
        tasks.add(task)
        return task
    }

    fun updateTask(task: TaskDto): TaskDto {
        val index = tasks.indexOfFirst { it.id == task.id }
        tasks[index] = task
        return tasks[index]
    }

    fun deleteTask(id: Long) {
        val tasksToDelete = tasks.find { it.id == id }
        if(tasksToDelete != null) {
            tasks.remove(tasksToDelete)
        } else {
            throw TaskNotFoundException(id)
        }
    }
}