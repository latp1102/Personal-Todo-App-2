package org.example.personaltodoapp2.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WelcomeController {
    @GetMapping("/")
    public String welcome() {
        return "welcome";
    }
    @GetMapping("/start")
    public String start(@RequestParam String name, HttpSession session) {
        if(name.isEmpty()) {
            return "welcome";
        }
        session.setAttribute("ownerName", name);
        return "redirect:/todos";
    }
}
