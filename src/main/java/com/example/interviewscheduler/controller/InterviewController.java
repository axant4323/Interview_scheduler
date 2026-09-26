package com.example.interviewscheduler.controller;

import com.example.interviewscheduler.model.Interview;
import com.example.interviewscheduler.repository.InterviewRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InterviewController {

    private final InterviewRepository interviewRepository;

    public InterviewController(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("interviews", interviewRepository.findAll());
        return "index";
    }

    @GetMapping("/add")
    public String addForm() {
        return "add";
    }

    @PostMapping("/add")
    public String addInterview(@RequestParam String candidateName,
                               @RequestParam String position,
                               @RequestParam String date) {
        interviewRepository.save(new Interview(candidateName, position, date));
        return "redirect:/";
    }
}
