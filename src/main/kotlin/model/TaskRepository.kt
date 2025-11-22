package com.example.model

object TaskRepository {

    private val tasks = mutableListOf(
        Task("homepage", "Design the main landing page (HTML/CSS)", Priority.High),
        Task("api_auth", "Implement JWT authentication", Priority.High),
        Task("db_schema", "Define user tables in database", Priority.Medium),
        Task("css_fix", "Fix header alignment on mobile", Priority.Low)
    )

    fun allTasks(): List<Task> = tasks

    fun tasksByPriority(priority: Priority) = tasks.filter {
        it.priority == priority
    }

    fun taskByName(name: String) = tasks.find {
        it.name.equals(name, ignoreCase = true)
    }

    fun addTask(task: Task) {
        if(taskByName(task.name) != null) {
            throw IllegalStateException("Cannot duplicate task names!")
        }
        tasks.add(task)
    }
}