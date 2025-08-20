package com.ra.repo;

import com.ra.model.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepo extends JpaRepository<Exam, Long> {
    Page<Exam> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
