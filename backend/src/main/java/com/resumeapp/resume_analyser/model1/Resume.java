package com.resumeapp.resume_analyser.model1;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resumes")
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;

    private String fileType;

    private LocalDateTime uploadedAt;

    @Column(columnDefinition = "TEXT")
    private String extractedText;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private user user;

    public Resume() {}

    public Resume(String filename, String fileType, user user) {
        this.filename = filename;
        this.fileType = fileType;
        this.uploadedAt = LocalDateTime.now();
        this.user = user;
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public String getExtractedText() {
        return extractedText;
    }

    public void setExtractedText(String extractedText) {
        this.extractedText = extractedText;
    }

    public user getUser() {
        return user;
    }

    public void setUser(user user) {
        this.user = user;
    }
}

