package com.ra.service;

import com.ra.model.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ExamService {
    List<Exam> findAll();

    Page<Exam> findAllExam(Pageable pageable);

    Page<Exam> searchExams(String keyword, Pageable pageable);

    Optional<Exam> findExamById(Long id);

    Exam createExam(Exam exam);

    Exam updateExam(Long id, Exam exam);

    void deleteExam(Long id);
}
