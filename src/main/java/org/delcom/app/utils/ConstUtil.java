package org.delcom.app.utils;

public class ConstUtil {
    
    // Pesan Response Standar
    public static final String MSG_SUCCESS = "Berhasil memproses permintaan";
    public static final String MSG_ERROR = "Terjadi kesalahan pada server";
    public static final String MSG_DATA_NOT_FOUND = "Data tidak ditemukan";
    
    // Role (Hanya untuk referensi String jika dibutuhkan di Controller)
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_PANITIA = "PANITIA";
    public static final String ROLE_MAHASISWA = "MAHASISWA";

    // Format Tanggal (Untuk konsistensi)
    public static final String DATE_FORMAT_INDO = "dd-MM-yyyy HH:mm";

    private ConstUtil() {
        // Private constructor agar class ini tidak bisa di-new
    }
}