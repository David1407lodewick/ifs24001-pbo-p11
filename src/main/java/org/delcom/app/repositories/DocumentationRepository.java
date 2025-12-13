package org.delcom.app.repositories;

import org.delcom.app.entities.Documentation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentationRepository extends JpaRepository<Documentation, Long> {
    
    // Ambil semua foto berdasarkan ID Acara
    List<Documentation> findByEventId(Long eventId);
}