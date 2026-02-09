package com.example.civic_fix.Controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.civic_fix.Entity.IssueUpdate;
import com.example.civic_fix.service.IssueUpdateService;

@RestController
@RequestMapping("/api/issue-updates")
public class IssueUpdateController {

    private final IssueUpdateService issueUpdateService;

    public IssueUpdateController(IssueUpdateService issueUpdateService) {
        this.issueUpdateService = issueUpdateService;
    }

    @PreAuthorize("hasAnyRole('OFFICER','ADMIN')")
    @PostMapping
    public IssueUpdate addUpdate(@RequestBody IssueUpdate issueUpdate) {
        return issueUpdateService.addUpdate(issueUpdate);
    }

    @GetMapping("/issue/{issueId}")
    public List<IssueUpdate> getUpdatesByIssue(@PathVariable Long issueId) {
        return issueUpdateService.getUpdatesByIssue(issueId);
    }
}