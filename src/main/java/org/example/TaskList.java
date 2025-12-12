package org.example;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class TaskList {
    private List<Task> taskList;

    public TaskList(List<Task> taskList){
        this.taskList = taskList;
    }

    public void createTask(Task task) throws DuplicatedTaskException {
        if (!taskList.contains(task)) {
            taskList.add(task);
        } else {
            throw new DuplicatedTaskException("Task already exists");
        }
    }

    public List<Task> listAllTasks(){
        return this.taskList.isEmpty() ? null : this.taskList;
    }

    public Task findById(UUID id) {
        return this.taskList.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean updateTask(
            UUID id,
            String newTitle,
            String newDescription,
            LocalDate newDueDate,
            String newStatus
    ) {
        Task task = findById(id);

        if (task == null) return false;
        if (newTitle != null) task.setTitle(newTitle);
        if (newDescription != null) task.setDescription(newDescription);
        if (newDueDate != null) task.setTodoDate(newDueDate);
        if (newStatus != null) task.setStatus(newStatus);

        return true;
    }

    public void deleteTask(UUID id){
        this.taskList.remove(findById(id));
    }

}
