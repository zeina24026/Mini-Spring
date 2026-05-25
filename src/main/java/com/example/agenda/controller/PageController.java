package com.example.agenda.controller;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.agenda.model.Event;
import com.example.agenda.model.Task;
import com.example.agenda.model.User;
import com.example.agenda.service.EventService;
import com.example.agenda.service.TaskService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private EventService eventService;

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        List<Task> tasks = taskService.getUserTasks(user.getId());
        List<Event> events = eventService.getUserEvents(user.getId());
        
        // Formatter pour les dates
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        
        // Convertir les tâches en Map pour Thymeleaf
        List<Map<String, Object>> tasksList = new ArrayList<>();
        for (Task task : tasks) {
            Map<String, Object> taskMap = new HashMap<>();
            taskMap.put("id", task.getId());
            taskMap.put("title", task.getTitle());
            taskMap.put("description", task.getDescription());
            taskMap.put("priority", task.getPriority());
            taskMap.put("date", task.getDate() != null ? task.getDate().format(dateFormatter) : "");
            taskMap.put("time", task.getTime() != null ? task.getTime().format(timeFormatter) : "");
            taskMap.put("completed", task.isCompleted());
            tasksList.add(taskMap);
        }
        
        // Convertir les événements en Map pour Thymeleaf
        List<Map<String, Object>> eventsList = new ArrayList<>();
        for (Event event : events) {
            Map<String, Object> eventMap = new HashMap<>();
            eventMap.put("id", event.getId());
            eventMap.put("title", event.getTitle());
            eventMap.put("location", event.getLocation());
            eventMap.put("description", event.getDescription());
            eventMap.put("date", event.getDate() != null ? event.getDate().format(dateFormatter) : "");
            eventMap.put("time", event.getTime() != null ? event.getTime().format(timeFormatter) : "");
            eventMap.put("completed", event.isCompleted());
            eventsList.add(eventMap);
        }

        model.addAttribute("tasks", tasksList);
        model.addAttribute("events", eventsList);
        model.addAttribute("user", user);

        return "dashboard";
    }

    // TASKS PAGE
    @GetMapping("/tasks")
    public String tasks(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Task> tasks = taskService.getUserTasks(user.getId());
        model.addAttribute("tasks", tasks);

        return "tasks";
    }

    // EVENTS PAGE
    @GetMapping("/events")
    public String events(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Event> events = eventService.getUserEvents(user.getId());
        model.addAttribute("events", events);

        return "events";
    }

    // ADD EVENT PAGE
@GetMapping("/add-event")
public String addEventPage(Model model, HttpSession session) {

    User user = (User) session.getAttribute("loggedUser");

    if (user == null) {
        return "redirect:/login";
    }

    List<Task> tasks = taskService.getUserTasks(user.getId());
    List<Event> events = eventService.getUserEvents(user.getId());

    model.addAttribute("user", user);
    model.addAttribute("tasks", tasks);
    model.addAttribute("events", events);

    return "add_event";
}
   
@GetMapping("/add-task")
public String addTaskPage(Model model, HttpSession session) {
    User user = (User) session.getAttribute("loggedUser");
    if (user == null) {
        return "redirect:/login";
    }
    model.addAttribute("user", user);
    return "add_task";  // Changé de "add_task" à "add-task"
}

    // HOME PAGE
    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
}