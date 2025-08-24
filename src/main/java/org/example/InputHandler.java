package org.example;


import java.util.Scanner;

public class InputHandler {
    private Scanner scanner;
    private TaskManager taskManager;

    public InputHandler(TaskManager taskManager) {
        this.scanner = new Scanner(System.in);
        this.taskManager = taskManager;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\nTask Management System:");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    handleAddTask();
                    break;
                case 2:
                    taskManager.viewAllTasks();
                    break;
                case 3:
                    handleMarkTaskAsCompleted();
                    break;
                case 4:
                    System.out.println("Exiting & Thank You");
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private void handleAddTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        System.out.print("Enter priority (Low, Medium, High): ");
        String priority = scanner.nextLine();

        System.out.print("Enter deadline (YYYY-MM-DD): ");
        String deadline = scanner.nextLine();

        taskManager.addTask(title, description, priority, deadline);
        System.out.println("Task added successfully.");
    }

    private void handleMarkTaskAsCompleted() {
        System.out.print("Enter task ID to mark as completed: ");
        int taskId = scanner.nextInt();
        taskManager.markTaskAsCompleted(taskId);
    }
}
