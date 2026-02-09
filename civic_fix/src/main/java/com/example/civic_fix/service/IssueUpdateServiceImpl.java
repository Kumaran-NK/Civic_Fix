package com.example.civic_fix.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.civic_fix.Entity.IssueUpdate;
import com.example.civic_fix.Repository.IssueUpdateRepository;

@Service
public class IssueUpdateServiceImpl implements IssueUpdateService {

    private final IssueUpdateRepository issueUpdateRepository;

    public IssueUpdateServiceImpl(IssueUpdateRepository issueUpdateRepository) {
        this.issueUpdateRepository = issueUpdateRepository;
    }

    @Override
    public IssueUpdate addUpdate(IssueUpdate issueUpdate) {
        return issueUpdateRepository.save(issueUpdate);
    }

    @Override
    public List<IssueUpdate> getUpdatesByIssue(Long issueId) {
        return issueUpdateRepository.findByIssue_IssueId(issueId);
    }
}