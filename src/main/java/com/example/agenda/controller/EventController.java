package com.example.agenda.controller;


import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.agenda.model.Event;
import com.example.agenda.model.User;
import com.example.agenda.service.EventService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping("/api/events/add-form")
    public String addEvent(@RequestParam String title,
            @RequestParam String location,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String time,
            @RequestParam(required = false) String description,
            @RequestParam(defaultValue = "false") boolean completed,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        Event event = new Event();

        event.setTitle(title);
        event.setLocation(location);
        if (date != null && !date.isBlank()) {
            event.setDate(LocalDate.parse(date));
        }
        if (time != null && !time.isBlank()) {
            event.setTime(LocalTime.parse(time));
        }
        event.setDescription(description);
        event.setCompleted(completed);
        event.setUser(user);

        eventService.save(event);

        return "redirect:/dashboard";
    }

    @GetMapping("/event/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteById(id);
        return "redirect:/dashboard";
    }

    @GetMapping("/event/edit/{id}")
    public String edit(@PathVariable Long id,
            Model model) {

        model.addAttribute("event",
                eventService.getEventById(id));

        return "edit-event";
    }

    @GetMapping("/event/complete/{id}")
    public String completeEvent(@PathVariable Long id) {

        Event event = eventService.getEventById(id);

        event.setCompleted(true);

        eventService.save(event);

        return "redirect:/dashboard";
    }

    @PostMapping("/event/update")
    public String updateEvent(@ModelAttribute Event event,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        event.setUser(user);

        eventService.save(event);

        return "redirect:/dashboard";
    }

}

