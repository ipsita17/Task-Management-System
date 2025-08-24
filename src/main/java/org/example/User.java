package org.example;


import java.util.ArrayList;
import java.util.List;

public class User {
    private int userId;
    private String username;
    private List<Task> tasks;

    public User(int userId, String username) {
        this.userId = userId;
        this.username = username;
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Task getTaskById(int taskId) {
        return tasks.stream()
                .filter(task -> task.getTaskId() == taskId)
                .findFirst()
                .orElse(null);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                '}';
    }
}
