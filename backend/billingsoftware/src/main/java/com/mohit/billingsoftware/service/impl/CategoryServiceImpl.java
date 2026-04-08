package com.mohit.billingsoftware.service.impl;

import com.mohit.billingsoftware.dto.CategoryRequest;
import com.mohit.billingsoftware.dto.CategoryResponse;
import com.mohit.billingsoftware.entity.Category;
import com.mohit.billingsoftware.repository.CategoryRepository;
import com.mohit.billingsoftware.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final FileUploadServiceImpl fileUploadService;

    @Override
    public CategoryResponse addCategory(CategoryRequest categoryRequest, MultipartFile file ){
        String imgUrl = fileUploadService.uploadFile(file);
        Category newCategory = convertToEntity(categoryRequest);
        newCategory.setImgUrl(imgUrl);
        newCategory = categoryRepository.save(newCategory);
       return convertToResponse(newCategory);
    }

    @Override
    public List<CategoryResponse> allCategory(){
        return categoryRepository.findAll()
                .stream()
                .map(Category -> convertToResponse(Category))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCategory(String categoryId){
        Category category = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(()->new RuntimeException("Not Found Category : "+categoryId));
        fileUploadService.deleteFile(category.getImgUrl());
        categoryRepository.delete(category);
    }

    private Category convertToEntity(CategoryRequest categoryRequest){
        return Category.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(categoryRequest.getName())
                .description(categoryRequest.getDescription())
                .bgColor(categoryRequest.getBgColor())
                .build();
    }

    private CategoryResponse convertToResponse(Category category){
        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .description(category.getDescription())
                .bgColor(category.getBgColor())
                .imgUrl(category.getImgUrl())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .build();
    }
}

