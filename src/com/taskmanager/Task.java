package com.taskmanager;

public class Task {
    private int id;
    private String title,priority;
    private boolean completed;
    public Task(int id,String title,String priority,boolean completed){
        this.id=id;
        this.title=title;
        this.priority=priority;
        this.completed=completed;
    }
    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getPriority(){
        return priority;
    }
    public boolean isCompleted(){
        return completed;
    }
    public void markCompleted(){
        completed=true;
    }
}
