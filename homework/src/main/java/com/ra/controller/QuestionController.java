package com.ra.controller;

import com.ra.model.Question;
import com.ra.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/questions")
public class QuestionController {
    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/exam/{examId}")
    public String list(@PathVariable Long examId,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "7") int size,
                       Model model) {
        Page<Question> questionPage = questionService.getQuestionByExam(examId, PageRequest.of(page, size));
        model.addAttribute("questions", questionPage.getContent());
        model.addAttribute("examId", examId);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", questionPage.getTotalPages());
        return "question/listQuestion";
    }

    @GetMapping("/exam/{examId}/add")
    public String addForm(@PathVariable Long examId, Model model) {
        model.addAttribute("question", new Question(null, examId));
        model.addAttribute("examId", examId);
        return "question/addQuestion";
    }

    @PostMapping("/exam/{examId}/add")
    public String add(@PathVariable Long examId,
                      @Valid @ModelAttribute Question question,
                      BindingResult result,
                      Model model) {
        if (result.hasErrors()) {
            model.addAttribute("examId", examId);
            return "question/addQuestion";
        }
        question.setExamId(examId);
        questionService.createQuestion(question);
        return "redirect:/questions/exam/" + examId;
    }

    @GetMapping("/exam/{examId}/edit/{id}")
    public String editForm(@PathVariable Long examId,
                           @PathVariable Long id,
                           Model model, RedirectAttributes ra) {
        return questionService.getQuestionById(id)
                .map(q -> {
                    q.setExamId(examId);
                    model.addAttribute("question", q);
                    return "question/editQuestion";
                })
                .orElseGet(() -> {
                    ra.addFlashAttribute("error", "Question not found");
                    return "redirect:/questions/exam/" + examId;
                });
    }

    @PostMapping("/exam/{examId}/edit")
    public String edit(@PathVariable Long examId,
                       @Valid @ModelAttribute Question question,
                       BindingResult result,
                       Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("examId", examId);
            return "question/editQuestion";
        }
        question.setExamId(examId);
        questionService.updateQuestion(question.getId(), question);
        ra.addFlashAttribute("success", "Cập nhật thành công");
        return "redirect:/questions/exam/" + examId;
    }

    @GetMapping("/exam/{examId}/delete/{id}")
    public String delete(@PathVariable Long examId,
                         @PathVariable Long id,
                         RedirectAttributes ra) {
        return questionService.getQuestionById(id)
                .map(q -> {
                    questionService.deleteQuestion(id);
                    ra.addFlashAttribute("success", "Xóa thành công");
                    return "redirect:/questions/exam/" + examId;
                })
                .orElseGet(() -> {
                    ra.addFlashAttribute("error", "Question not found");
                    return "redirect:/questions/exam/" + examId;
                });
    }
}
