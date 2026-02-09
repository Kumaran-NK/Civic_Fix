package com.example.civic_fix.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.civic_fix.Entity.Attachment;

public interface AttachmentService {

     Attachment uploadAttachment(Long issueId, MultipartFile file);
    List<Attachment> getAttachmentsByIssue(Long issueId);

    Attachment getAttachmentById(Long attachmentId);
}