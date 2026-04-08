package com.mohit.billingsoftware.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {

    private String categoryId;
    private String name;
    private String description;
    private String bgColor;
    private String imgUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
