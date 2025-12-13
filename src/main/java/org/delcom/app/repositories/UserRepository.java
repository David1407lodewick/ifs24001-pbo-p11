package org.delcom.app.repositories;

import org.delcom.app.entities.User;
import org.delcom.app.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    // Untuk Login: cari user berdasarkan email
    Optional<User> findByEmail(String email);

    // Cek apakah email sudah terdaftar (untuk Register)
    boolean existsByEmail(String email);
    
    // (Opsional) Cari user berdasarkan Role (misal admin mau lihat siapa saja panitia)
    List<User> findByRole(Role role);
}