package org.delcom.app.controllers;

import org.delcom.app.dto.ChartDataDto;
import org.delcom.app.services.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private StatsService statsService;

    // GET /api/dashboard/stats/category
    @GetMapping("/stats/category")
    public List<ChartDataDto> getStatsByCategory() {
        return statsService.getEventsByCategory();
    }

    // GET /api/dashboard/stats/month
    @GetMapping("/stats/month")
    public List<ChartDataDto> getStatsByMonth() {
        return statsService.getEventsByMonth();
    }
}