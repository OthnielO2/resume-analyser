package com.resumeapp.resume_analyser.repository;

import com.resumeapp.resume_analyser.model1.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;



@Repository
public interface userRepository extends JpaRepository<user, Long> {
    Optional<user> findByEmail(String email);
}
