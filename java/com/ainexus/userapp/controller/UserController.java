package com.ainexus.userapp.controller;

import com.ainexus.userapp.model.User;
import com.ainexus.userapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Redirect root to login
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    // Show signup page
    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    // Handle signup
    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                        @RequestParam String email,
                        @RequestParam String password,
                        @RequestParam String address,
                        Model model) {
        try {
            userService.registerUser(username, email, password, address);
            return "redirect:/login?success";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "signup";
        }
    }

    // Show login page
    @GetMapping("/login")
    public String showLoginPage(@RequestParam(required = false) String success, Model model) {
        if (success != null) {
            model.addAttribute("message", "Registration successful! Please login.");
        }
        return "login";
    }

    // Handle login
    @PostMapping("/login")
    public String login(@RequestParam String email,
                       @RequestParam String password,
                       HttpSession session,
                       Model model) {
        User user = userService.authenticateUser(email, password);
        if (user != null) {
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }

    // Show home page
    @GetMapping("/home")
    public String showHomePage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        User user = userService.getUserById(userId);
        model.addAttribute("user", user);
        return "home";
    }

    // Show update profile page
    @GetMapping("/update-profile")
    public String showUpdateProfilePage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        User user = userService.getUserById(userId);
        model.addAttribute("user", user);
        return "update-profile";
    }

    // Handle update profile
    @PostMapping("/update-profile")
    public String updateProfile(@RequestParam String username,
                               @RequestParam String address,
                               HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        userService.updateUser(userId, username, address);
        session.setAttribute("username", username);
        return "redirect:/home";
    }

    // Handle logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
