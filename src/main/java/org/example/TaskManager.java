package org.example;


import java.time.LocalDate;
import java.util.List;

public class TaskManager {
    private User user;

    public TaskManager(User user) {
        this.user = user;
    }

    public void addTask(String title, String description, String priority, String deadline) {
        int taskId = user.getTasks().size() + 1;
        Task task = new Task(taskId, title, description, priority, LocalDate.parse(deadline));
        user.addTask(task);
    }

    public void markTaskAsCompleted(int taskId) {
        Task task = user.getTaskById(taskId);
        if (task != null) {
            task.markAsCompleted();
        } else {
            System.out.println("Task not found!");
        }
    }

    public void viewAllTasks() {
        List<Task> tasks = user.getTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (Task task : tasks) {
                System.out.println(task);
            }
        }
    }
}
