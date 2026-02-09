package com.example.civic_fix.service;

import java.util.List;

import com.example.civic_fix.Entity.IssueUpdate;

public interface IssueUpdateService {
    IssueUpdate addUpdate(IssueUpdate issueUpdate);

    List<IssueUpdate> getUpdatesByIssue(Long issueId);
}
