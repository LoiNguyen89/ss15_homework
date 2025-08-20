package com.ra.controller;

import com.ra.model.History;
import com.ra.service.HistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/history")
public class HistoryController {
    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }
    @GetMapping
    public String history(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "7")int size,
                          Model model){
        Page<History> historyList = historyService.getAllHistory(PageRequest.of(page, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", historyList.getTotalPages());
        return "history";
    }

}
