package com.flare.flare.controller;

import com.flare.flare.model.App;
import com.flare.flare.repo.AppRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppController {

    private final AppRepository repo;

    public AppController(AppRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("users", repo.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String addUser(@RequestParam String name, @RequestParam String email) {
        repo.save(new App(name, email));
        return "redirect:/";
    }
}