package org.example;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class main {
    public static void main(String[] args) throws DuplicatedTaskException {
        TaskList taskList = new TaskList(new ArrayList<>());
        String menu = "Tasks\n1.Create new task\n2. List all tasks\n3. Update a task\n4. Delete a task\n5. Quit";
        boolean start = true;
        while(start){
            String option = JOptionPane.showInputDialog(menu);
            switch (option){
                case "1":
                    String title = JOptionPane.showInputDialog("Title: ");
                    String description = JOptionPane.showInputDialog("Description:");
                    String dueStr = JOptionPane.showInputDialog("Todo date (YYYY-MM-DD):");
                    String status = JOptionPane.showInputDialog("Status:");

                    LocalDate todoDate;
                    try {
                        todoDate = LocalDate.parse(dueStr);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Invalid date. Using today.");
                        todoDate = LocalDate.now();
                    }

                    Task task = new Task(title, description, todoDate, status);
                    taskList.createTask(task);

                    JOptionPane.showMessageDialog(null, "Task created:\n" + task);
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, taskList.listAllTasks());
                    break;
                case "3":
                    //TODO
                    break;
                case "4":
                    //TODO
                    break;
                case "5":
                    start = false;
                    break;
            }
        }



    }
}
