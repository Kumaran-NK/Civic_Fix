package com.example.civic_fix.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.civic_fix.Entity.Attachment;
import com.example.civic_fix.Entity.Issue;
import com.example.civic_fix.Entity.User;
import com.example.civic_fix.Repository.AttachmentRepository;
import com.example.civic_fix.Repository.IssueRepository;
import com.example.civic_fix.Repository.UserRepository;

import java.util.*;

@Service
public class AttachmentServiceImpl implements AttachmentService {

    private final AttachmentRepository attachmentRepository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    public AttachmentServiceImpl(
            AttachmentRepository attachmentRepository,
            IssueRepository issueRepository,
            UserRepository userRepository,
            FileStorageService fileStorageService) {

        this.attachmentRepository = attachmentRepository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public Attachment uploadAttachment(Long issueId, MultipartFile file) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        // Get logged-in userId from SecurityContext
        Long userId = Long.parseLong(
                org.springframework.security.core.context.SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal()
                        .toString()
        );

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String filePath = fileStorageService.saveFile(file);

        Attachment attachment = new Attachment();
        attachment.setIssue(issue);
        attachment.setUploadedBy(user);
        attachment.setFileUrl(filePath);
        attachment.setFileType(file.getContentType());

        return attachmentRepository.save(attachment);
    }

    @Override
    public List<Attachment> getAttachmentsByIssue(Long issueId) {
        return attachmentRepository.findByIssue_IssueId(issueId);
    }

    @Override
    public Attachment getAttachmentById(Long attachmentId) {
        return attachmentRepository.findById(attachmentId)
                .orElseThrow(() -> new RuntimeException("Attachment not found"));
    }

}
