package com.resumeapp.resume_analyser.controller;

import com.resumeapp.resume_analyser.model1.Resume;
import com.resumeapp.resume_analyser.model1.user;
import com.resumeapp.resume_analyser.repository.resumeRepository;
import com.resumeapp.resume_analyser.repository.userRepository;
import com.resumeapp.resume_analyser.service.resumeTextExtractorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.security.Principal;
import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class resumeController {

    @Autowired
    private resumeRepository resumeRepository;

    @Autowired
    private userRepository userRepository;

    @Autowired
    private resumeTextExtractorService extractor;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file, Principal principal) {
        try {
            user user = userRepository.findByEmail(principal.getName()).orElseThrow();

            String extractedText = extractor.extractText(file);

            Resume resume = new Resume();
            resume.setFilename(file.getOriginalFilename());
            resume.setFileType(file.getContentType());
            resume.setUploadedAt(LocalDateTime.now());
            resume.setUser(user);
            resume.setExtractedText(extractedText);

            Resume saved = resumeRepository.save(resume);

            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}

