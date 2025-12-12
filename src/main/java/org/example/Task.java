package org.example;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Task {

    private UUID id;
    private String title;
    private String description;
    private LocalDate createdAt;
    private LocalDate modifiedAt;
    private LocalDate todoDate;
    private String status;

    public Task(String title, String description, LocalDate todoDate, String status) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.description = description;
        this.todoDate = todoDate;
        this.status = status;
        this.createdAt = LocalDate.now();
        this.modifiedAt = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public LocalDate getModifiedAt() {
        return modifiedAt;
    }

    public LocalDate getTodoDate() {
        return todoDate;
    }

    public String getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
        this.modifiedAt = LocalDate.now();
    }

    public void setDescription(String description) {
        this.description = description;
        this.modifiedAt = LocalDate.now();
    }

    public void setTodoDate(LocalDate todoDate) {
        this.todoDate = todoDate;
        this.modifiedAt = LocalDate.now();
    }

    public void setStatus(String status) {
        this.status = status;
        this.modifiedAt = LocalDate.now();
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Task {" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", modifiedAt=" + modifiedAt +
                ", todoDate=" + todoDate +
                ", status='" + status + '\'' +
                '}';
    }
}
