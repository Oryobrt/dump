package com.sari.controller;

import com.sari.model.User;
import com.sari.repository.UserRepository;
import com.sari.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;

    public AuthController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }


    @GetMapping("/register")
    public String registerForm(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/store";
        }
        model.addAttribute("user", new User());
        return "register"; 
    }

    @PostMapping("/register")
        public String registerSubmit(@ModelAttribute User user, Model model) {
            try {
            userService.register(user);
                return "redirect:/login";
            } catch (Exception e) {
                model.addAttribute("error", e.getMessage());
                return "register";
    }
}

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/store";
        }
        return "login";
    }

    @GetMapping("/")
    public String index() {
        return "login";
    }
    

    @PostMapping("/login")
    public String loginSubmit(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {

    User user = userService.findByUsername(username).orElse(null);
    if (user != null && user.getPassword().equals(password)) {
        session.setAttribute("loggedInUser", user);
        return "redirect:/store";
    } else {
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }
}

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}   