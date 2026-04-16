package com.example.demo;

import com.example.demo.user.model.Role;
import com.example.demo.user.model.User;
import com.example.demo.user.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	// ✅ Initial Super Admin Creation
	@Bean
	CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
		return args -> {
			if (repo.findByEmail("superadmin@gmail.com").isEmpty()) {

				User user = new User();
				user.setEmail("superadmin@gmail.com");
				user.setPassword(encoder.encode("admin123"));
				user.setRole(Role.SUPER_ADMIN);

				repo.save(user);

				System.out.println("✅ Super Admin Created!");
			} else {
				System.out.println("⚡ Super Admin already exists");
			}
		};
	}
}