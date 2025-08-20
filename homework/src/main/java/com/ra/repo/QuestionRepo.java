package com.ra.repo;

import com.ra.model.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepo extends JpaRepository<Question, Long> {
    Page<Question> findByExamId(Long examId, Pageable pageable);

    List<Question> findByExamId(Long examId);
}
