package com.example.todoappkmp

import com.example.todoappkmp.model.TodoItem
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

class TodoLogicTests {

    @Test
    fun testAddTodoItem() {
        val items = mutableListOf<TodoItem>() // Using mutableListOf as mutableStateListOf might not be available
        val taskTitle = "New Task"

        // Simulate onAddTodo logic
        val newId = (items.mapNotNull { it.id.toIntOrNull() }.maxOrNull() ?: 0) + 1
        val newItem = TodoItem(id = newId.toString(), task = taskTitle, isCompleted = false)
        items.add(newItem)

        assertEquals(1, items.size)
        assertEquals(taskTitle, items[0].task)
        assertFalse(items[0].isCompleted)
    }

    @Test
    fun testToggleTodoItem() {
        val initialItem = TodoItem(id = "1", task = "Test Task", isCompleted = false)
        val items = mutableListOf<TodoItem>(initialItem)

        // Simulate onToggleTodo logic - first toggle
        val itemToToggle = items.first { it.id == "1" }
        val index = items.indexOf(itemToToggle)
        items[index] = itemToToggle.copy(isCompleted = !itemToToggle.isCompleted)

        assertTrue(items[0].isCompleted)

        // Simulate onToggleTodo logic - second toggle
        val itemToToggleAgain = items.first { it.id == "1" }
        val indexAgain = items.indexOf(itemToToggleAgain)
        items[indexAgain] = itemToToggleAgain.copy(isCompleted = !itemToToggleAgain.isCompleted)

        assertFalse(items[0].isCompleted)
    }

    @Test
    fun testDeleteTodoItem() {
        val initialItem = TodoItem(id = "1", task = "Test Task", isCompleted = false)
        val items = mutableListOf<TodoItem>(initialItem)

        // Simulate onDeleteTodo logic
        val itemToDeleteId = "1"
        items.removeIf { it.id == itemToDeleteId }

        assertTrue(items.isEmpty())
    }
}
