package com.app_uiyy667_hbbsy.tasknest.ui

import android.app.Application
import androidx.lifecycle.*
import com.app_uiyy667_hbbsy.tasknest.data.Task
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    
    private val _allTasks = MutableLiveData<MutableList<Task>>(mutableListOf())
    val allTasks: LiveData<List<Task>> = _allTasks.map { it.toList() }

    init {
        // Initial mock data
        val initialTasks = mutableListOf(
            Task(1, "Q4 Financial Report Review", "Analyze the revenue streams...", "Finance", "High", System.currentTimeMillis(), false),
            Task(2, "Product Design Sync", "Discuss new features...", "Design", "Medium", System.currentTimeMillis() + 3600000, true),
            Task(3, "Update Brand Guidelines", "Refresh the logo usage...", "Marketing", "High", System.currentTimeMillis() + 7200000, false),
            Task(4, "Sprint Planning Session", "Plan next two weeks...", "Dev Ops", "Medium", System.currentTimeMillis() + 86400000, false)
        )
        _allTasks.value = initialTasks
    }

    fun insert(task: Task) {
        val currentList = _allTasks.value ?: mutableListOf()
        val newTask = if (task.id == 0) task.copy(id = (currentList.maxOfOrNull { it.id } ?: 0) + 1) else task
        currentList.add(newTask)
        _allTasks.value = currentList
    }

    fun update(task: Task) {
        val currentList = _allTasks.value ?: mutableListOf()
        val index = currentList.indexOfFirst { it.id == task.id }
        if (index != -1) {
            currentList[index] = task
            _allTasks.value = currentList
        }
    }

    fun delete(task: Task) {
        val currentList = _allTasks.value ?: mutableListOf()
        currentList.removeIf { it.id == task.id }
        _allTasks.value = currentList
    }

    fun deleteAll() {
        _allTasks.value = mutableListOf()
    }

    fun getTaskById(id: Int): Task? {
        return _allTasks.value?.find { it.id == id }
    }
}
