package com.example.pr3.models;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class Task {

    private String id;
    private String title;
    private String description;
    private boolean completed;
    private List<Subtask> subtasks;
    private LocalDate reminder;
    private String remindAt;


    public Task() {
        this.id = UUID.randomUUID().toString();
    }


    public Task(String id, String title, String description, boolean completed,
                List<Subtask> subtasks, LocalDate reminder, String remindAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.subtasks = subtasks;
        this.reminder = reminder;
        this.remindAt = remindAt;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public List<Subtask> getSubtasks() { return subtasks; }
    public void setSubtasks(List<Subtask> subtasks) { this.subtasks = subtasks; }

    public LocalDate getReminder() { return reminder; }
    public void setReminder(LocalDate reminder) { this.reminder = reminder; }

    public String getRemindAt() { return remindAt; }
    public void setRemindAt(String remindAt) { this.remindAt = remindAt; }
}