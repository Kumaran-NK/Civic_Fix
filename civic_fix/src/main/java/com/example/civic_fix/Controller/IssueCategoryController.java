package com.example.civic_fix.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.civic_fix.Entity.IssueCategory;
import com.example.civic_fix.service.IssueCategoryService;




@RestController
@RequestMapping("/api/issue-categories")
public class IssueCategoryController {
    private final IssueCategoryService issueCategoryService;

    public IssueCategoryController(IssueCategoryService issueCategoryService){
        this.issueCategoryService = issueCategoryService;
    }

    @PostMapping
    public IssueCategory createCategory(@RequestBody IssueCategory issueCategory){
        return issueCategoryService.createIssueCategory(issueCategory);
    }

    @GetMapping
    public List<IssueCategory> getAllCategories(){
        return issueCategoryService.getAllCategories();
    }
    
    @GetMapping("/{categoryId}")
    public IssueCategory getCategoryById( @PathVariable Long categoryId){
        return issueCategoryService.getCategoryById(categoryId);
    }
    
    
    
}
