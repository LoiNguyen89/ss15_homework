package com.ra.controller;

import com.ra.model.Exam;
import com.ra.service.ExamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {
    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @GetMapping
    public String showAllExam(Model model) {
        List<Exam> examList = examService.findAll();
        model.addAttribute("exams", examList);
        return "exam/listExam";
    }

    @GetMapping("/add")
    public String showAddExamForm(Model model) {
        model.addAttribute("exam", new Exam());
        return "exam/addExam";
    }

    @PostMapping("/add")
    public String addExam(@ModelAttribute("exam") Exam exam, Model model, RedirectAttributes redirectAttributes) {
        Exam newExam = examService.createExam(exam);

        redirectAttributes.addFlashAttribute("success", "Add Exam Success");
        return "redirect:/exams";

    }

    @GetMapping("/edit/{id}")
    public String showEditExamForm(@PathVariable("id") Long id, Model model) {
        return examService.findExamById(id)
                .map(exam -> {
                    model.addAttribute("exam", exam);
                    return "exam/editExam";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Not found");
                    return "exam/listExam";
                });
    }

    @PostMapping("/edit")
    public String editExam(@ModelAttribute("exam") Exam exam, Model model, RedirectAttributes redirectAttributes) {
        Exam updateExam = examService.updateExam(exam.getId(), exam);

        redirectAttributes.addFlashAttribute("success", "Update Exam Success");
        return "redirect:/exams";

    }

    @GetMapping("/delete/{id}")
    public String deleteExam(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        return examService.findExamById(id)
                .map(exam -> {
                    examService.deleteExam(id);
                    redirectAttributes.addFlashAttribute("success", "Delete Success");
                    return "redirect:/exams";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Not found");
                    return "exam/listExam";
                });
    }
}
