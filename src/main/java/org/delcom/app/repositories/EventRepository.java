package org.delcom.app.repositories;

import org.delcom.app.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    
    // 1. Filter Acara berdasarkan Kategori
    List<Event> findByCategory(String category);

    // 2. Query Khusus untuk CHART: Menghitung jumlah acara per kategori
    // Hasil: [["Seminar", 10], ["Lomba", 5]]
    @Query("SELECT e.category, COUNT(e) FROM Event e GROUP BY e.category")
    List<Object[]> countEventsByCategory();

    // 3. Query Khusus untuk CHART: Menghitung acara per bulan (dikelompokkan)
    // Note: Syntax FUNCTION('MONTH', ...) tergantung database (MySQL/H2 support ini)
    @Query("SELECT MONTH(e.eventDate), COUNT(e) FROM Event e GROUP BY MONTH(e.eventDate)")
    List<Object[]> countEventsByMonth();
}