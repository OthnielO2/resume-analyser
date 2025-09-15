package com.resumeapp.resume_analyser.controller;

import com.resumeapp.resume_analyser.model1.jobDescription;
import com.resumeapp.resume_analyser.model1.user;
import com.resumeapp.resume_analyser.repository.jobDescriptionRepository;
import com.resumeapp.resume_analyser.repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.security.Principal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/job")
public class jobDescriptionController {

    @Autowired
    private jobDescriptionRepository jobDescriptionRepository;

    @Autowired
    private userRepository userRepository;

    @PostMapping("/upload")
    public jobDescription uploadJob(@RequestParam("title") String title,
                            @RequestParam("description") String description,
                            Principal principal) {
        // get authenticated user
        user user = userRepository.findByEmail(principal.getName()).orElseThrow();

        jobDescription jd = new jobDescription();
        jd.setTitle(title);
        jd.setDescription(description);
        jd.setCreatedAt(LocalDateTime.now());
        jd.setUser(user);

        jobDescription saved = jobDescriptionRepository.save(jd);

        return saved;
    }
}
