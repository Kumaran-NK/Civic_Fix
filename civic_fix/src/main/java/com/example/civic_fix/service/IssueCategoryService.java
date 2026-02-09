package com.example.civic_fix.service;

import java.util.List;

import com.example.civic_fix.Entity.IssueCategory;

public interface IssueCategoryService {
    
    IssueCategory createIssueCategory(IssueCategory issueCategory);

    List<IssueCategory> getAllCategories();

    IssueCategory getCategoryById(Long categoryId);
}
