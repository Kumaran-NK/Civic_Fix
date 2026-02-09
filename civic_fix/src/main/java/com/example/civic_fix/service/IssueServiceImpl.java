package com.example.civic_fix.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.civic_fix.Entity.Department;
import com.example.civic_fix.Entity.Issue;
import com.example.civic_fix.Entity.IssueCategory;
import com.example.civic_fix.Entity.User;
import com.example.civic_fix.Repository.DepartmentRepository;
import com.example.civic_fix.Repository.IssueCategoryRepository;
import com.example.civic_fix.Repository.IssueRepository;
import com.example.civic_fix.Repository.UserRepository;
import com.example.civic_fix.dto.AssignIssueRequest;
import com.example.civic_fix.dto.CreateIssueRequest;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;
    private final UserRepository userRepository;
    private final IssueCategoryRepository issueCategoryRepository;
    private final DepartmentRepository departmentRepository;
    public IssueServiceImpl(
            IssueRepository issueRepository,
            UserRepository userRepository,
            IssueCategoryRepository issueCategoryRepository,
            DepartmentRepository departmentRepository) {

        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
        this.issueCategoryRepository = issueCategoryRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Issue createIssue(CreateIssueRequest request) {

        Long userId = Long.parseLong(
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getPrincipal()
                        .toString()
        );

        User reporter = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        IssueCategory category = issueCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Issue issue = new Issue();
        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setReportedBy(reporter);
        issue.setCategory(category);
        issue.setLatitude(request.getLatitude());
        issue.setLongitude(request.getLongitude());

        issue.setStatus("REPORTED");
        issue.setAssignedDepartment(null);
        issue.setAssignedOfficer(null);

        return issueRepository.save(issue);
    }

    @Override
    public Issue getIssueById(Long issueId) {
        return issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
    }

    @Override
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    @Override
    public List<Issue> getIssuesByUser(Long userId) {
        return issueRepository.findByReportedBy_UserId(userId);
    }

    @Override
    public List<Issue> getIssuesByDepartment(Long departmentId) {
        return issueRepository.findByAssignedDepartment_DepartmentId(departmentId);
    }

    @Override
    public List<Issue> getIssuesByStatus(String status) {
        return issueRepository.findByStatus(status);
    }

    @Override
    public Issue assignIssue(AssignIssueRequest request) {

        Issue issue = issueRepository.findById(request.getIssueId())
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        User officer = userRepository.findById(request.getOfficerId())
                .orElseThrow(() -> new RuntimeException("Officer not found"));

        // 🚨 SAFETY CHECK
        if (!officer.getRole().name().equals("OFFICER")) {
            throw new RuntimeException("User is not an officer");
        }

        issue.setAssignedDepartment(department);
        issue.setAssignedOfficer(officer);
        issue.setAssignedAt(LocalDateTime.now());
        issue.setStatus("ASSIGNED");

        return issueRepository.save(issue);
    }

}
