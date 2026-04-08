package com.mohit.billingsoftware.controller;


import com.mohit.billingsoftware.dto.CategoryRequest;
import com.mohit.billingsoftware.dto.CategoryResponse;
import com.mohit.billingsoftware.service.CategoryService;
import com.mohit.billingsoftware.service.impl.CategoryServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryServiceImpl categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse addCategory(@RequestPart("category") String categoryString, @RequestPart("file")MultipartFile file){
        // here we are converting categoryString into categoryRequest object through objectMapper
        ObjectMapper objectMapper = new ObjectMapper();

        try{
            //we get the object(CategoryRequest class) from the objectMapper
            CategoryRequest request = objectMapper.readValue(categoryString, CategoryRequest.class);
         return categoryService.addCategory(request,file);
        }
        catch (Exception ex){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Exception occured while passing the json" +ex.getMessage());

        }
    }

    @GetMapping("/getAll")
    @ResponseStatus(HttpStatus.OK)
    public List<CategoryResponse> getAllCategory(){
        return categoryService.allCategory();
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{categoryId}")
    public void deleteCategory(@PathVariable String categoryId){
        try{
            categoryService.deleteCategory(categoryId);
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
