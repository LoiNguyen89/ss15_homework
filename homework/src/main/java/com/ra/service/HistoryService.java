package com.ra.service;

import com.ra.model.Exam;
import com.ra.model.History;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface HistoryService {
    Page<History> getAllHistory(Pageable pageable);

    History save(History history);

    List<History> getHistoryByExam(Exam exam);
}
