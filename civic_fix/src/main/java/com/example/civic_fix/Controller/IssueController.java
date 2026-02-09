package com.example.civic_fix.Controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.civic_fix.Entity.Issue;
import com.example.civic_fix.dto.AssignIssueRequest;
import com.example.civic_fix.dto.CreateIssueRequest;
import com.example.civic_fix.service.IssueService;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PreAuthorize("hasRole('CITIZEN')")
    @PostMapping
    public Issue createIssue(@RequestBody CreateIssueRequest request) {
    return issueService.createIssue(request);
    }

    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    @PreAuthorize("hasAnyRole('OFFICER','ADMIN')")
    @GetMapping
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/user/{userId}")
    public List<Issue> getIssuesByUser(@PathVariable Long userId) {
        return issueService.getIssuesByUser(userId);
    }

    @PreAuthorize("hasAnyRole('OFFICER','ADMIN')")
    @GetMapping("/department/{deptId}")
    public List<Issue> getIssuesByDepartment(@PathVariable Long deptId) {
        return issueService.getIssuesByDepartment(deptId);
    }

    @GetMapping("/status/{status}")
    public List<Issue> getIssuesByStatus(@PathVariable String status) {
        return issueService.getIssuesByStatus(status);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/assign")
    public Issue assignIssue(@RequestBody AssignIssueRequest request) {
        return issueService.assignIssue(request);
    }
}
