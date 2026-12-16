package com.taskmanager;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
public class TaskList {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    public void addTask(String title, String priority) {
        Task task = new Task(nextId, title, priority, false);
        tasks.add(task);
        nextId++;
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available");
        } else {
            tasks.sort(Comparator.comparing(Task::isCompleted));
            for (Task task : tasks) {
                String status;
                if (task.isCompleted()) {
                     status="Completed";
                }
                else{
                    status="Pending";
                }
                System.out.println("=======================");
                System.out.println("ID:" + task.getId());
                System.out.println("Title:"+task.getTitle());
                System.out.println("Priority:"+task.getPriority());
                System.out.println("Status:" + status);
                System.out.println("=======================");
            }
        }
    }
    public void completeTask(int id){
        boolean found=false;
        for (Task task : tasks) {
                if (task.getId() == id) {
                    found = true;
                    if (task.isCompleted()) {System.out.println("Task already completed!");}
                    else {
                    task.markCompleted();
                    System.out.println("Task completed successfully!");
                }
                    break;
            }
        }
        if (!found) {
            System.out.println("Task ID not found.");
    }
}
}
