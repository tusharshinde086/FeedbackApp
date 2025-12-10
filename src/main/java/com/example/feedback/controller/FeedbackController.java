package com.example.feedback.controller;

import com.example.feedback.dao.FeedbackDao;
import com.example.feedback.model.Feedback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackDao dao;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("list", dao.list());
        return "list";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("feedback", new Feedback());
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Feedback feedback) {
        dao.save(feedback);
        return "redirect:/feedback/list";
    }
}
