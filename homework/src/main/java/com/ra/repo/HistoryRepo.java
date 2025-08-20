package com.ra.repo;

import com.ra.model.Exam;
import com.ra.model.History;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoryRepo extends JpaRepository<History, Long> {
    List<History> findByExam(Exam exam);
}
