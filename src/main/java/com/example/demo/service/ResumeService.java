package com.example.demo.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.Candidate;
import com.example.demo.repository.CandidateRepository;

@Service
public class ResumeService {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private CandidateRepository candidateRepository;

    // Upload Resume
    public String uploadResume(Long candidateId, MultipartFile file) throws IOException {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));

        // Create upload folder if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_DIR);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate unique file name
        String fileName = "candidate_" + candidateId + "_" + file.getOriginalFilename();

        Path filePath = uploadPath.resolve(fileName);

        // Save file
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Save path in database
        candidate.setResumeUrl(filePath.toString());

        candidateRepository.save(candidate);

        return "Resume Uploaded Successfully";
    }

    // View Resume Path
    public Path getResume(Long candidateId) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));

        return Paths.get(candidate.getResumeUrl());
    }
}