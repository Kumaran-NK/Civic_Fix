package com.example.civic_fix.service;

import java.util.List;

import com.example.civic_fix.Entity.Issue;
import com.example.civic_fix.dto.AssignIssueRequest;
import com.example.civic_fix.dto.CreateIssueRequest;

public interface IssueService {
    Issue createIssue(CreateIssueRequest request);

    Issue getIssueById(Long issueId);

    List<Issue> getAllIssues();

    List<Issue> getIssuesByUser(Long userId);

    List<Issue> getIssuesByDepartment(Long departmentId);

    List<Issue> getIssuesByStatus(String status);

    Issue assignIssue(AssignIssueRequest request);

}
