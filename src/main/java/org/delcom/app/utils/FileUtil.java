package org.delcom.app.utils;

import org.springframework.web.multipart.MultipartFile;
import java.util.Arrays;
import java.util.List;

public class FileUtil {

    // Daftar ekstensi yang diizinkan
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png", "webp");

    /**
     * Cek apakah file adalah gambar yang valid
     */
    public static boolean isImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return false;
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null) return false;

        // Ambil ekstensi file (misal: "foto.jpg" -> "jpg")
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();

        return ALLOWED_EXTENSIONS.contains(extension);
    }

    /**
     * Membersihkan nama file dari karakter aneh
     */
    public static String sanitizeFileName(String fileName) {
        return fileName.replaceAll("[^a-zA-Z0-9\\.\\-_]", "_");
    }
}