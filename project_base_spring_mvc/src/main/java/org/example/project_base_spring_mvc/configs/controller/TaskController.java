package org.example.project_base_spring_mvc.configs.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.configs.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private static List<TaskItem> taskList = new ArrayList<>();

    static {
        taskList.add(new TaskItem(
            UUID.randomUUID().toString(),
            "Hoàn thành báo cáo IT",
            LocalDate.now().plusDays(5),
            "HIGH"
        ));
        taskList.add(new TaskItem(
            UUID.randomUUID().toString(),
            "Review code Spring MVC",
            LocalDate.now().plusDays(3),
            "MEDIUM"
        ));
        taskList.add(new TaskItem(
            UUID.randomUUID().toString(),
            "Cập nhật tài liệu dự án",
            LocalDate.now().plusDays(7),
            "LOW"
        ));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/form")
    public String showForm(Model model) {
        if (!model.containsAttribute("taskItem")) {
            model.addAttribute("taskItem", new TaskItem());
        }
        return "task-form";
    }

    @PostMapping("/save")
    public String saveTask(@Valid TaskItem taskItem, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "task-form";
        }

        taskItem.setId(UUID.randomUUID().toString());
        taskList.add(taskItem);

        return "redirect:/tasks";
    }
}

