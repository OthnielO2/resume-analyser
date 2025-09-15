package com.resumeapp.resume_analyser.repository;

import com.resumeapp.resume_analyser.model1.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface resumeRepository extends JpaRepository<Resume, Long> {
}
