package com.example.agenda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.agenda.model.User;
import com.example.agenda.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    // REGISTER
    @PostMapping("/register-form")
    public String registerForm(@RequestParam String name,
            @RequestParam String email,
            @RequestParam String password) {

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        userService.register(user);

        // تحويل مباشر إلى dashboard
        return "redirect:/dashboard";
    }

    // LOGIN
    @PostMapping("/login-form")
    public String loginForm(@RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        User user = userService.login(email, password);

        if (user != null) {

            session.setAttribute("loggedUser", user);

            return "redirect:/dashboard";
        }

        return "Invalid Login";
    }

}