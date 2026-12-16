
package com.taskmanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskList taskList = new TaskList();

        int choice = 0;

        do {
            System.out.println("\n========== TASK MANAGER ==========");
            System.out.println("1. Add task");
            System.out.println("2. List tasks");
            System.out.println("3. Complete task");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();

            try {
                choice = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine().trim();

                    if (title.isEmpty()) {
                        System.out.println("Task title cannot be empty!");
                        break;
                    }

                    System.out.print("Enter priority (HIGH/MEDIUM/LOW): ");
                    String priority = sc.nextLine().trim().toUpperCase();

                    if (!priority.equals("HIGH") &&
                            !priority.equals("MEDIUM") &&
                            !priority.equals("LOW")) {

                        System.out.println(
                                "Invalid priority! Please enter HIGH, MEDIUM, or LOW."
                        );
                        break;
                    }

                    taskList.addTask(title, priority);
                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    taskList.listTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID to complete: ");

                    String idInput = sc.nextLine();

                    try {
                        int id = Integer.parseInt(idInput.trim());
                        taskList.completeTask(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid task ID!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Task Manager...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
