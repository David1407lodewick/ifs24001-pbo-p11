package org.delcom.app.entities;

public enum Role {
    ADMIN,      // Bisa segalanya
    PANITIA,    // Bisa CRUD Acara & Dokumentasi
    MAHASISWA   // Hanya bisa Daftar Acara & Lihat
}