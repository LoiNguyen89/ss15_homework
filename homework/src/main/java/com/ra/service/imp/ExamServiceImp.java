package com.ra.service.imp;

import com.ra.model.Exam;
import com.ra.repo.ExamRepo;
import com.ra.service.ExamService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExamServiceImp implements ExamService {
    private final ExamRepo examRepo;

    public ExamServiceImp(ExamRepo examRepo) {
        this.examRepo = examRepo;
    }


    @Override
    public List<Exam> findAll() {
        return examRepo.findAll();
    }

    @Override
    public Page<Exam> findAllExam(Pageable pageable) {
        return examRepo.findAll(pageable);
    }

    @Override
    public Page<Exam> searchExams(String keyword, Pageable pageable) {
        return examRepo.findByTitleContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public Optional<Exam> findExamById(Long id) {
        return examRepo.findById(id);
    }

    @Override
    public Exam createExam(Exam exam) {
        return examRepo.save(exam);
    }

    @Override
    public Exam updateExam(Long id, Exam exam) {
        return examRepo.findById(id)
                .map(e -> {
                    e.setTitle(exam.getTitle());
                    e.setDescription(exam.getDescription());
                    return examRepo.save(e);
                })
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    public void deleteExam(Long id) {
        examRepo.deleteById(id);
    }
}
