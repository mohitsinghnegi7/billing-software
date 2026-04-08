package com.mohit.billingsoftware.service;

import com.mohit.billingsoftware.dto.CategoryRequest;
import com.mohit.billingsoftware.dto.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CategoryService {
    CategoryResponse addCategory(CategoryRequest categoryRequest, MultipartFile file);

    List<CategoryResponse> allCategory();

    void deleteCategory(String categoryId);
}
