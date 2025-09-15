package com.resumeapp.resume_analyser.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class resumeMatcherService {

    public matchResult match(String resumeText, String jobText) {
        // Guard against null inputs
        String safeResumeText = (resumeText == null) ? "" : resumeText;
        String safeJobText = (jobText == null) ? "" : jobText;

        // Normalize: lowercase, remove punctuation
        String resume = safeResumeText.toLowerCase().replaceAll("[^a-z0-9 ]", " ");
        String job = safeJobText.toLowerCase().replaceAll("[^a-z0-9 ]", " ");

        // Split into words
        Set<String> resumeWords = new HashSet<>(Arrays.asList(resume.split("\\s+")));
        Set<String> jobWords = new HashSet<>(Arrays.asList(job.split("\\s+")));

        // Remove empty tokens that can result from normalization
        resumeWords.remove("");
        jobWords.remove("");

        // Find matches and missing
        Set<String> matched = new HashSet<>(resumeWords);
        matched.retainAll(jobWords);

        Set<String> missing = new HashSet<>(jobWords);
        missing.removeAll(resumeWords);

        double matchPercentage = (jobWords.isEmpty()) 
                ? 0 
                : (matched.size() * 100.0 / jobWords.size());

        return new matchResult(matchPercentage, new ArrayList<>(missing), new ArrayList<>(matched));
    }
}

