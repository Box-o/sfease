package com.example.todoappkmp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.todoappkmp.model.TodoItem
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun TodoItemView(item: TodoItem, onToggle: () -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = item.isCompleted,
            onCheckedChange = { onToggle() }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = item.task,
            textDecoration = if (item.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        IconButton(onClick = onDelete) {
            Icon(Icons.Filled.Delete, contentDescription = "Delete item")
        }
    }
}

@Preview
@Composable
fun PreviewTodoItemView() {
    TodoItemView(
        item = TodoItem("1", "Sample Task", false),
        onToggle = {},
        onDelete = {}
    )
}

@Preview
@Composable
fun PreviewTodoItemViewCompleted() {
    TodoItemView(
        item = TodoItem("2", "Completed Task", true),
        onToggle = {},
        onDelete = {}
    )
}

@Composable
fun TodoList(items: List<TodoItem>, onToggle: (TodoItem) -> Unit, onDelete: (TodoItem) -> Unit) {
    LazyColumn {
        items(items) { item ->
            TodoItemView(
                item = item,
                onToggle = { onToggle(item) },
                onDelete = { onDelete(item) }
            )
        }
    }
}

@Preview
@Composable
fun PreviewTodoList() {
    val sampleItems = listOf(
        TodoItem("1", "Buy groceries"),
        TodoItem("2", "Walk the dog", true),
        TodoItem("3", "Read a book")
    )
    TodoList(items = sampleItems, onToggle = {}, onDelete = {})
}

@Composable
fun AddTodoView(onAdd: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("New Todo") },
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = {
            if (text.isNotBlank()) {
                onAdd(text)
                text = ""
            }
        }) {
            Text("Add")
        }
    }
}

@Preview
@Composable
fun PreviewAddTodoView() {
    AddTodoView(onAdd = {})
}

@Composable
fun AppView() {
    val todoItems = remember { mutableStateListOf<TodoItem>() }

    val onAddTodo: (String) -> Unit = { taskTitle ->
        val newId = (todoItems.mapNotNull { it.id.toIntOrNull() }.maxOrNull() ?: 0) + 1
        val newItem = TodoItem(id = newId.toString(), task = taskTitle, isCompleted = false)
        todoItems.add(newItem)
    }

    val onToggleTodo: (TodoItem) -> Unit = { item ->
        val index = todoItems.indexOfFirst { it.id == item.id }
        if (index != -1) {
            todoItems[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }

    val onDeleteTodo: (TodoItem) -> Unit = { item ->
        todoItems.removeIf { it.id == item.id }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        AddTodoView(onAdd = onAddTodo)
        TodoList(
            items = todoItems,
            onToggle = onToggleTodo,
            onDelete = onDeleteTodo
        )
    }
}

@Preview
@Composable
fun PreviewAppView() {
    AppView()
}
