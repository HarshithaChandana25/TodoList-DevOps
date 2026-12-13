
package com.todo;

public class Todo {
    private String task;
    private boolean completed;

    public Todo(String task) {
        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("Task cannot be empty");
        }
        this.task = task;
        this.completed = false;
    }

    public String getTask() {
        return task;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        return task + (completed ? " [Completed]" : " [Pending]");
    }
}
