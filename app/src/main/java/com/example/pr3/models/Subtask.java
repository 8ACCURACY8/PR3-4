package com.example.pr3.models;

public class Subtask {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Subtask(boolean completed, String title) {
        this.completed = completed;
        this.title = title;
    }

    private boolean completed;

}
