package org.delcom.app.services;

import org.delcom.app.dto.ChartDataDto;
import org.delcom.app.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StatsService {

    @Autowired
    private EventRepository eventRepository;

    // Statistik Acara per Kategori
    public List<ChartDataDto> getEventsByCategory() {
        List<Object[]> results = eventRepository.countEventsByCategory();
        
        // Convert Object[] dari database ke DTO agar rapi di JSON
        return results.stream()
                .map(row -> new ChartDataDto((String) row[0], (Long) row[1]))
                .collect(Collectors.toList());
    }

    // Statistik Acara per Bulan
    public List<ChartDataDto> getEventsByMonth() {
        List<Object[]> results = eventRepository.countEventsByMonth();
        
        return results.stream()
                .map(row -> new ChartDataDto("Bulan ke-" + row[0], (Long) row[1]))
                .collect(Collectors.toList());
    }
}