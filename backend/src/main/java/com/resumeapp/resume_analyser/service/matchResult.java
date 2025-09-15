package com.resumeapp.resume_analyser.service;

import java.util.List;

public class matchResult {
    private double matchPercentage;
    private List<String> missingSkills;
    private List<String> matchedSkills;

    public matchResult(double matchPercentage, List<String> missingSkills, List<String> matchedSkills) {
        this.matchPercentage = matchPercentage;
        this.missingSkills = missingSkills;
        this.matchedSkills = matchedSkills;
    }

    public double getMatchPercentage() {
        return matchPercentage;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }
}

