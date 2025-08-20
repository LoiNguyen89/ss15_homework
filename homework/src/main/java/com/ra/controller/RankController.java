package com.ra.controller;

import com.ra.model.Exam;
import com.ra.model.History;
import com.ra.model.Rank;
import com.ra.service.ExamService;
import com.ra.service.HistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/rank")
public class RankController {
    private final ExamService examService;
    private final HistoryService historyService;

    public RankController(ExamService examService, HistoryService historyService) {
        this.examService = examService;
        this.historyService = historyService;
    }

    @GetMapping
    public String showRanking(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "8") int size,
                              Model model) {
        Page<Exam> examPage = examService.findAllExam(PageRequest.of(page, size));

        List<Rank> rankList = examPage.stream()
                .map(exam -> new Rank(
                        exam,
                        historyService.getHistoryByExam(exam).stream()
                                .max(Comparator.comparingInt(History::getCorrectAnswers))
                                .orElse(null)
                ))
                .toList();

        model.addAttribute("ranks", rankList);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", examPage.getTotalPages());
        return "rank";
    }
}
