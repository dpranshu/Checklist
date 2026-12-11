package com.example.checklist

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ChecklistViewModel: ViewModel() {

    var task by mutableStateOf("")
    var tasks by mutableStateOf(listOf<Task>())

    fun onTaskChange(newTask: String){ task = newTask }

    fun addTask(){
        if(task.isBlank()){ return }
         tasks = tasks + Task(title = task)
        task = ""
//        Pehle task me likha hua hai - jaise "Maths"
//        Phir tasks = tasks + task se wo "Maths" tasks wali list me chala jata hai
//        Phir task = "" se task khaali ho jata hai, taaki naya likh sako
    }

//    fun toggleTask(taskToToggle: Task) {
//        tasks = tasks.map { oneTask ->
//            if (oneTask == taskToToggle) {
//                oneTask.copy(isDone = !oneTask.isDone)
//            } else {
//                oneTask
//            }
//        }
//    }

    fun toggleTask(taskToToggle: Task){
        tasks = tasks.map { oneTask ->
            if (oneTask == taskToToggle){
                oneTask.copy(isDone = !oneTask.isDone)
            } else{
                oneTask
            }
        }

    }


}