package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.ResumeService;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    // ==========================
    // Upload Resume
    // ==========================
    @PostMapping("/upload/{candidateId}")
    public ResponseEntity<String> uploadResume(
            @PathVariable Long candidateId,
            @RequestParam("file") MultipartFile file)
            throws IOException {

        String message = resumeService.uploadResume(candidateId, file);

        return ResponseEntity.ok(message);
    }

    // ==========================
    // View / Download Resume
    // ==========================
    @GetMapping("/view/{candidateId}")
    public ResponseEntity<Resource> viewResume(
            @PathVariable Long candidateId)
            throws IOException {

        Path path = resumeService.getResume(candidateId);

        ByteArrayResource resource =
                new ByteArrayResource(Files.readAllBytes(path));

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(Files.size(path))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=" + path.getFileName())
                .body(resource);
    }

    // ==========================
    // Download Resume
    // ==========================
    @GetMapping("/download/{candidateId}")
    public ResponseEntity<Resource> downloadResume(
            @PathVariable Long candidateId)
            throws IOException {

        Path path = resumeService.getResume(candidateId);

        ByteArrayResource resource =
                new ByteArrayResource(Files.readAllBytes(path));

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(Files.size(path))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=" + path.getFileName())
                .body(resource);
    }
} 