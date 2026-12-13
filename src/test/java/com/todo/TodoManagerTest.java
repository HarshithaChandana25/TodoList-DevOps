package com.todo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodoManagerTest {

    @Test
    void testAddTask() {
        TodoManager manager = new TodoManager();
        manager.addTask("Complete assignment");

        assertEquals(1, manager.getTasks().size());
        assertEquals("Complete assignment",
                manager.getTasks().get(0).getTask());
    }

    @Test
    void testCompleteTask() {
        TodoManager manager = new TodoManager();
        manager.addTask("Study Java");

        assertTrue(manager.completeTask(0));
        assertTrue(manager.getTasks().get(0).isCompleted());
    }

    @Test
    void testDeleteTask() {
        TodoManager manager = new TodoManager();
        manager.addTask("Submit report");

        assertTrue(manager.deleteTask(0));
        assertEquals(0, manager.getTasks().size());
    }

    @Test
    void testInvalidTaskIndex() {
        TodoManager manager = new TodoManager();

        assertFalse(manager.completeTask(0));
        assertFalse(manager.deleteTask(0));
    }

    @Test
    void testEmptyTask() {
        TodoManager manager = new TodoManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.addTask(""));
    }
}