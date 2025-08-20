package com.ra.service.imp;

import com.ra.model.Exam;
import com.ra.model.History;
import com.ra.repo.HistoryRepo;
import com.ra.service.HistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoryServiceImp implements HistoryService {
    private final HistoryRepo historyRepo;

    public HistoryServiceImp(HistoryRepo historyRepo) {
        this.historyRepo = historyRepo;
    }

    @Override
    public Page<History> getAllHistory(Pageable pageable) {
        return historyRepo.findAll(pageable);
    }

    @Override
    public History save(History history) {
        return historyRepo.save(history);
    }

    @Override
    public List<History> getHistoryByExam(Exam exam) {
        return historyRepo.findByExam(exam);
    }
}
