package com.ra.controller;

import com.ra.model.Exam;
import com.ra.service.ExamService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    private final ExamService examService;

    public HomeController(ExamService examService) {
        this.examService = examService;
    }

    @GetMapping
    public String listExamInHome(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "") String keyword,
                                 Model model) {
        int size = 7;
        Page<Exam> examPage;

        if (keyword != null && !keyword.isEmpty()) {
            examPage = examService.searchExams(keyword, PageRequest.of(page, size));
            model.addAttribute("keyword", keyword);
        } else {
            examPage = examService.findAllExam(PageRequest.of(page, size));
        }

        model.addAttribute("exams", examPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", examPage.getTotalPages());
        return "home";
    }

    @GetMapping("/play/enterUsername/{examId}")
    public String enterUsername(@PathVariable("examId") Long examId, Model model) {
        model.addAttribute("examId", examId);
        return "enterUsername";
    }
}
