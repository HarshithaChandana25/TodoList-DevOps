
package com.todo;

import java.util.ArrayList;
import java.util.List;

public class TodoManager {
    private final List<Todo> tasks = new ArrayList<>();

    public void addTask(String task) {
        tasks.add(new Todo(task));
    }

    public List<Todo> getTasks() {
        return new ArrayList<>(tasks);
    }

    public boolean completeTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            return false;
        }
        tasks.get(index).markCompleted();
        return true;
    }

    public boolean deleteTask(int index) {
        if (index < 0 || index >= tasks.size()) {
            return false;
        }
        tasks.remove(index);
        return true;
    }
}
