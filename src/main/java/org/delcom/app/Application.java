package org.delcom.app;

import org.delcom.app.entities.Role;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	/**
	 * DATA SEEDER (Pengisi Data Otomatis)
	 * Berjalan setiap kali aplikasi start.
	 */
	@Bean
	CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			// 1. Cek apakah ADMIN sudah ada?
			String emailAdmin = "admin@kampus.ac.id";
			
			if (userRepository.findByEmail(emailAdmin).isEmpty()) {
				// 2. Jika belum ada (Database Kosong), buat Admin baru
				User admin = new User();
				admin.setName("Super Admin");
				admin.setEmail(emailAdmin);
				admin.setPassword(passwordEncoder.encode("admin123")); // Password di-hash
				admin.setRole(Role.ADMIN);

				userRepository.save(admin);
				
				System.out.println("=========================================");
				System.out.println("✅  AKUN ADMIN BERHASIL DIBUAT OTOMATIS");
				System.out.println("📧  Email    : " + emailAdmin);
				System.out.println("🔑  Password : admin123");
				System.out.println("=========================================");
			} else {
				System.out.println("⚡ Aplikasi berjalan. Admin sudah tersedia.");
			}
		};
	}

}