package com.taskmanager;
import java.util.List;
import java.util.ArrayList;
public class TaskList {
    private List<Task> tasks=new ArrayList<>();
    private int nextId=1;
    public void addTask(String title,String priority){
        Task task=new Task(nextId, title, priority, false);
        tasks.add(task);
        nextId++;
    }
}
