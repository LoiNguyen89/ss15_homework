package com.ra.service;

import com.ra.model.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface QuestionService {
    Page<Question> getQuestionByExam(Long examId, Pageable pageable);

    List<Question> getQuestionByExamId(Long examId);

    Optional<Question> getQuestionById(Long id);

    Question createQuestion(Question question);

    Question updateQuestion(Long id, Question question);

    void deleteQuestion(Long id);

}
