package com.example.civic_fix.Controller;

import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.civic_fix.Entity.Attachment;
import com.example.civic_fix.service.AttachmentService;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;

import java.util.*;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {

    private final AttachmentService attachmentService;

    public AttachmentController(AttachmentService attachmentService) {
        this.attachmentService = attachmentService;
    }

    @PreAuthorize("hasRole('CITIZEN')")
    @PostMapping
    public Attachment uploadAttachment(
            @RequestParam Long issueId,
            @RequestParam MultipartFile file) {

        return attachmentService.uploadAttachment(issueId, file);
    }

    @GetMapping("/issue/{issueId}")
    public List<Attachment> getAttachmentsByIssue(@PathVariable Long issueId) {
        return attachmentService.getAttachmentsByIssue(issueId);
    }

    @GetMapping("/{attachmentId}/download")
public ResponseEntity<Resource> downloadAttachment(@PathVariable Long attachmentId) {

    Attachment attachment;
        attachment = attachmentService
                .getAttachmentById(attachmentId);

    Path filePath = Paths.get(attachment.getFileUrl());

    Resource resource;
    try {
        resource = new UrlResource(filePath.toUri());
    } catch (Exception e) {
        throw new RuntimeException("File not found");
    }

    return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(
                    attachment.getFileType() != null
                            ? attachment.getFileType()
                            : "application/octet-stream"
            ))
            .header(HttpHeaders.CONTENT_DISPOSITION,
                    "inline; filename=\"" + filePath.getFileName() + "\"")
            .body(resource);
}

}
