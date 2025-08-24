package org.example;

public class Main {
    public static void main(String[] args) {
        // Create a User
        User user = new User(1, "John Doe");

        // Create TaskManager
        TaskManager taskManager = new TaskManager(user);

        // Handle user input
        InputHandler inputHandler = new InputHandler(taskManager);
        inputHandler.showMenu();
    }
}
