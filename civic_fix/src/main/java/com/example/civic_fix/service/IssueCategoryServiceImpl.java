package com.example.civic_fix.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.civic_fix.Entity.IssueCategory;
import com.example.civic_fix.Repository.IssueCategoryRepository;

@Service
public class IssueCategoryServiceImpl implements IssueCategoryService{
    private final IssueCategoryRepository issueCategoryRepository;

    public IssueCategoryServiceImpl(IssueCategoryRepository issueCategoryRepository){
        this.issueCategoryRepository = issueCategoryRepository;
    }

    @Override
    public IssueCategory createIssueCategory(IssueCategory issueCategory){

        if(issueCategoryRepository.existsByName(issueCategory.getName())){
            throw new RuntimeException("Issue category already exists");
        }

        return issueCategoryRepository.save(issueCategory);
    }

    @Override
    public List<IssueCategory> getAllCategories(){
        return issueCategoryRepository.findAll();
    }


    @Override
    public IssueCategory getCategoryById(Long categoryId){
        return issueCategoryRepository.findById(categoryId).orElseThrow(() -> new RuntimeException("CategoryId does not exist"));
    }
}
