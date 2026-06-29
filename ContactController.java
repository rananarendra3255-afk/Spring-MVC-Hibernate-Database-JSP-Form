package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.entity.User;
import com.service.UserService;

@Controller
public class ContactController {

    @Autowired
    private UserService userService;

    @ModelAttribute
    public void commonDataForModel(Model model) {
        model.addAttribute("myheader", "Created by Narendra Rana");
        model.addAttribute("mydesc", "Home for Program");
    }

    @RequestMapping("/contact")
    public String showForm() {
        return "contact";
    }

    @RequestMapping("/register")
    public String handleForm(@ModelAttribute User user, Model model) {

        int id = userService.createUser(user);

        model.addAttribute("msg", "User saved successfully");
        model.addAttribute("id", id);
        model.addAttribute("user", user);

        return "success";
    }
}