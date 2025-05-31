package com.example.todoappkmp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import com.example.todoappkmp.model.TodoItem
import java.util.UUID

class TodoViewModel {
    val todoItems = mutableStateListOf<TodoItem>()

    fun addTodo(task: String) {
        val newItem = TodoItem(id = UUID.randomUUID().toString(), task = task)
        todoItems.add(newItem)
    }

    fun toggleTodoItem(item: TodoItem) {
        val index = todoItems.indexOf(item)
        if (index != -1) {
            todoItems[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }

    fun deleteTodoItem(item: TodoItem) {
        todoItems.remove(item)
    }
}
