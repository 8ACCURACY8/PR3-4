package com.example.pr3.models;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class TasksViewModel extends ViewModel {

    private List<Task> tasks = new ArrayList<>();

    public TasksViewModel() {

        tasks.add(new Task("1", "First Task", "Description 1", false, new ArrayList<>(), null, "10:00"));
        tasks.add(new Task("2", "Second Task", "Description 2", true, new ArrayList<>(), null, "12:00"));
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }


    public void addTask(Task task) {
        this.tasks.add(task);
    }
}