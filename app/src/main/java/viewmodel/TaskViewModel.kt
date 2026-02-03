package com.example.btktm_tuan7.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.btktm_tuan7.data.Task
import com.example.btktm_tuan7.data.TaskDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = TaskDatabase.getDatabase(application).taskDao()
    val allTasks: LiveData<List<Task>> = dao.getAllTasks().asLiveData()
    fun insert(title: String, description: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val newTask = Task(title = title, description = description)
            dao.insertTask(newTask)
        }
    }
}