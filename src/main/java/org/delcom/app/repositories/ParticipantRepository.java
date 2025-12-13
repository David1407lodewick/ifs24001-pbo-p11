package org.delcom.app.repositories;

import org.delcom.app.entities.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    
    // 1. Cek apakah user sudah daftar di acara ini? (Biar gak double)
    boolean existsByUserIdAndEventId(UUID userId, Long eventId);

    // 2. Lihat semua peserta di satu acara tertentu (Untuk Admin/Panitia)
    List<Participant> findByEventId(Long eventId);

    // 3. Lihat semua acara yang diikuti oleh satu user (Untuk halaman 'Acara Saya')
    List<Participant> findByUserId(UUID userId);

    // 4. Hitung jumlah peserta di acara tertentu (Untuk cek kuota & Statistik)
    long countByEventId(Long eventId);
}