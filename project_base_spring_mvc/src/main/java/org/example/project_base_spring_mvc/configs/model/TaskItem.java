package org.example.project_base_spring_mvc.configs.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TaskItem {
    private String id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, message = "Tiêu đề phải có tối thiểu 5 ký tự")
    private String title;

    @NotNull(message = "Hạn hoàn thành không được để trống")
    @FutureOrPresent(message = "Hạn hoàn thành phải là ngày ở tương lai")
    private LocalDate deadline;

    @NotBlank(message = "Mức độ ưu tiên không được để trống")
    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Mức độ ưu tiên chỉ được phép là HIGH, MEDIUM, hoặc LOW")
    private String priority;
    public TaskItem() {}
    public TaskItem(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
