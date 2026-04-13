package com.example.loginandregister.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
 
import com.example.loginandregister.model.User;
import com.example.loginandregister.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class RegisterController {

    @Autowired
    UserService userService;

    @Autowired
    com.example.loginandregister.repository.UserRepository userRepository;
    
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute("user") User user) {
        userService.saveUser(user);
        return "login";
    }

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("error", "");
        return "login";
    }
    
    @PostMapping("/loginform")
    public String showLoginForm(@RequestParam String email,
                                @RequestParam String password, Model model, HttpSession session) {
        User user = userRepository.findByEmail(email);
        if (user == null || !user.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
        session.setAttribute("user", user);
        return "home";
    }

    @GetMapping("/home")
    public String home(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "login";
        }
        return "home";
    }
}

