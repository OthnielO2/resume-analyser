package com.resumeapp.resume_analyser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.resumeapp.resume_analyser.model1.user;
import com.resumeapp.resume_analyser.repository.userRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ResumeAnalyserApplication {

	public static void main(String[] args) {
		SpringApplication.run(ResumeAnalyserApplication.class, args);
	}

	@Bean
    CommandLineRunner run(userRepository userRepository) {
        return args -> {
            user user = new user("test@example.com", "password123");
            userRepository.save(user);
            System.out.println("Test user saved to database!");
        };
    }

}
