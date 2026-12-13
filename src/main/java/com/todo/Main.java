
package com.todo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TodoManager manager = new TodoManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    try {
                        manager.addTask(scanner.nextLine());
                        System.out.println("Task added successfully!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    if (manager.getTasks().isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (int i = 0; i < manager.getTasks().size(); i++) {
                            System.out.println((i + 1) + ". " + manager.getTasks().get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number: ");
                    try {
                        int complete = Integer.parseInt(scanner.nextLine()) - 1;
                        System.out.println(manager.completeTask(complete)
                                ? "Task completed!" : "Invalid task number.");
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                    break;

                case 4:
                    System.out.print("Enter task number: ");
                    try {
                        int delete = Integer.parseInt(scanner.nextLine()) - 1;
                        System.out.println(manager.deleteTask(delete)
                                ? "Task deleted!" : "Invalid task number.");
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
