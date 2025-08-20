package com.ra.controller;

import com.ra.model.History;
import com.ra.model.Question;
import com.ra.service.ExamService;
import com.ra.service.HistoryService;
import com.ra.service.QuestionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/play")
public class PlayController {
    private final QuestionService questionService;
    private final ExamService examService;
    private final HistoryService historyService;

    public PlayController(QuestionService questionService, ExamService examService, HistoryService historyService) {
        this.questionService = questionService;
        this.examService = examService;
        this.historyService = historyService;
    }

    @PostMapping("/saveInfo")
    public String saveInfo(@RequestParam("username") String username,
                           @RequestParam("examId") Long examId,
                           HttpSession session) {
        session.setAttribute("username", username);
        session.setAttribute("correctAnswers", 0);
        session.setAttribute("wrongAnswers", 0);
        return "redirect:/play/exam/" + examId;
    }

    @GetMapping("/exam/{examId}")
    public String startExam(@PathVariable("examId") Long examId,
                            @RequestParam(name = "index", defaultValue = "0") int index,
                            HttpSession session,
                            Model model) {
        List<Question> questionList = questionService.getQuestionByExamId(examId);

        if (questionList.isEmpty()) {
            model.addAttribute("error", "Bài thi không có câu hỏi nào");
            return "home";
        }
        if (index >= questionList.size()) {
            String username = (String) session.getAttribute("username");
            int correct = (int) session.getAttribute("correctAnswers");
            int wrong = (int) session.getAttribute("wrongAnswers");

            History history = new History();
            history.setUsername(username);
            examService.findExamById(examId).ifPresent(history::setExam);
            history.setCorrectAnswers(correct);
            history.setWrongAnswer(wrong);
            history.setComplete(true);
            historyService.save(history);
            session.removeAttribute("correctAnswers");
            session.removeAttribute("wrongAnswers");

            model.addAttribute("username", username);
            model.addAttribute("exam", history.getExam());
            model.addAttribute("correctAnswers", correct);
            model.addAttribute("wrongAnswers", wrong);
            return "result";
        }

        model.addAttribute("total", questionList.size());
        model.addAttribute("examId", examId);
        model.addAttribute("index", index);
        model.addAttribute("question", questionList.get(index));
        return "play";
    }

    @PostMapping("/exam/{examId}/question/{questionId}")
    public String chooseAnswer(@PathVariable("examId") Long examId,
                               @PathVariable("questionId") Long questionId,
                               @RequestParam("answer") String answer,
                               @RequestParam("index") int index,
                               HttpSession session) {
        Question question = questionService.getQuestionById(questionId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy câu hỏi"));

        int correct = (int) session.getAttribute("correctAnswers");
        int wrong = (int) session.getAttribute("wrongAnswers");

        if (question.getAnswerTrue().equalsIgnoreCase(answer)) {
            session.setAttribute("correctAnswers", correct + 1);
        } else {
            session.setAttribute("wrongAnswers", wrong + 1);
        }
        return "redirect:/play/exam/" + examId + "?index=" + (index + 1);
    }
}
