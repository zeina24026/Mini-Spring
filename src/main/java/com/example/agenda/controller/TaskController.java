package com.example.agenda.controller;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.agenda.model.Task;
import com.example.agenda.model.User;
import com.example.agenda.service.TaskService;

import jakarta.servlet.http.HttpSession;

@Controller
@CrossOrigin
public class TaskController {

    @Autowired
    private TaskService taskService;

@PostMapping("/api/tasks/add-form")
public String addTask(
        @RequestParam String title,
        @RequestParam String description,
        @RequestParam String priority,
        @RequestParam LocalDate date,
        @RequestParam LocalTime time,
        @RequestParam(defaultValue = "false") boolean completed,
        HttpSession session) {

    User user = (User) session.getAttribute("loggedUser");

    if (user == null) {
        return "redirect:/login";
    }

    Task task = new Task();

    task.setTitle(title);
    task.setDescription(description);
    task.setPriority(priority);
    task.setDate(date);
    task.setTime(time);
    task.setCompleted(completed);
    task.setUser(user);

    taskService.addTask(task);

    return "redirect:/dashboard";
}

    // API: Get tasks by userId
    @GetMapping("/api/tasks/user/{userId}")
    @ResponseBody
    public List<Task> getTasks(@PathVariable Long userId) {
        return taskService.getUserTasks(userId);
    }

    // API: Delete task
    @DeleteMapping("/api/tasks/delete/{id}")
    @ResponseBody
    public void deleteTaskApi(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    // API: Update task
    @PutMapping("/api/tasks/update/{id}")
    @ResponseBody
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // UI: Delete task and redirect to tasks page
    @GetMapping("/task/delete/{id}")
    public String deleteTaskPage(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/dashboard";
    }

    // UI: Mark task as completed and redirect
    @GetMapping("/task/complete/{id}")
    public String completeTask(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        if (task != null) {
            task.setCompleted(true);
            taskService.save(task);
        }
        return "redirect:/dashboard";
    }

    // UI: Edit form page
    @GetMapping("/task/edit/{id}")
    public String editTaskPage(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/login.html";
        }

        Task task = taskService.getTaskById(id);
        model.addAttribute("task", task);
        return "edit-task";
    }

    // UI: Update via form
    @PostMapping("/task/update")
    public String updateTaskForm(@ModelAttribute Task task, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login.html";
        }

        Task existingTask = taskService.getTaskById(task.getId());

        if (existingTask != null) {

            existingTask.setTitle(task.getTitle());
            existingTask.setDescription(task.getDescription());
            existingTask.setPriority(task.getPriority());
            existingTask.setCompleted(task.isCompleted());
            existingTask.setDate(task.getDate());
            existingTask.setTime(task.getTime());

            taskService.save(existingTask);
        }

        return "redirect:/dashboard";
    }
}

