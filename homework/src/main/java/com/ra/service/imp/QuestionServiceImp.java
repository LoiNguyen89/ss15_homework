package com.ra.service.imp;

import com.ra.model.Question;
import com.ra.repo.QuestionRepo;
import com.ra.service.QuestionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionServiceImp implements QuestionService {
    private final QuestionRepo questionRepo;

    public QuestionServiceImp(QuestionRepo questionRepo) {
        this.questionRepo = questionRepo;
    }

    @Override
    public Page<Question> getQuestionByExam(Long examId, Pageable pageable) {
        return questionRepo.findByExamId(examId, pageable);
    }

    @Override
    public List<Question> getQuestionByExamId(Long examId) {
        return questionRepo.findByExamId(examId);
    }

    @Override
    public Optional<Question> getQuestionById(Long id) {
        return questionRepo.findById(id);
    }

    @Override
    public Question createQuestion(Question question) {
        return questionRepo.save(question);
    }

    @Override
    public Question updateQuestion(Long id, Question question) {
        return questionRepo.findById(id)
                .map(q -> {
                    q.setExamId(question.getExamId());
                    q.setContent(question.getContent());
                    q.setAnswerA(question.getAnswerA());
                    q.setAnswerB(question.getAnswerB());
                    q.setAnswerC(question.getAnswerC());
                    q.setAnswerD(question.getAnswerD());
                    q.setAnswerTrue(question.getAnswerTrue());
                    return questionRepo.save(q);
                })
                .orElseThrow(() -> new RuntimeException("Question not found"));
    }

    @Override
    public void deleteQuestion(Long id) {
        questionRepo.deleteById(id);
    }
}
