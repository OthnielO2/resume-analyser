package com.resumeapp.resume_analyser.controller;

import com.resumeapp.resume_analyser.model1.Resume;
import com.resumeapp.resume_analyser.model1.jobDescription;
import com.resumeapp.resume_analyser.repository.resumeRepository;
import com.resumeapp.resume_analyser.repository.jobDescriptionRepository;
import com.resumeapp.resume_analyser.service.matchResult;
import com.resumeapp.resume_analyser.service.resumeMatcherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/match")
public class matchController {

    @Autowired
    private resumeRepository resumeRepository;

    @Autowired
    private jobDescriptionRepository jobDescriptionRepository;

    @Autowired
    private resumeMatcherService matcherService;

    @PostMapping
    public matchResult match(@RequestBody matchRequest request) {
        Resume resume = resumeRepository.findById(request.getResumeId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));
        jobDescription job = jobDescriptionRepository.findById(request.getJobId())
                .orElseThrow(() -> new RuntimeException("Job description not found"));

        return matcherService.match(resume.getExtractedText(), job.getDescription());
    }
}

