package Kha2;

import java.util.ArrayList;

public class TaskManagement {
    private ArrayList<Task> tasks = new ArrayList<>();
    private int autoId = 1;

    public void addTask(String taskName, String status) {
        tasks.add(new Task(autoId++, taskName, status));
        System.out.println("Task added successfully.");
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        System.out.println("===== TASK LIST =====");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        Task task = findTaskById(taskId);

        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        task.setStatus(status);
        System.out.println("Task status updated successfully.");
    }

    public void deleteTask(int taskId) {
        Task task = findTaskById(taskId);

        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        tasks.remove(task);
        System.out.println("Task deleted successfully.");
    }

    public void searchTaskByName(String taskName) {
        boolean found = false;

        for (Task task : tasks) {
            if (task.getTaskName().toLowerCase().contains(taskName.toLowerCase())) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No task found with that name.");
        }
    }

    public void taskStatistics() {
        int completed = 0;
        int notCompleted = 0;

        for (Task task : tasks) {
            if (task.getStatus().equalsIgnoreCase("đã hoàn thành")) {
                completed++;
            } else if (task.getStatus().equalsIgnoreCase("chưa hoàn thành")) {
                notCompleted++;
            }
        }

        System.out.println("Completed tasks: " + completed);
        System.out.println("Not completed tasks: " + notCompleted);
    }

    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}