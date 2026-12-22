package com.inventory_api.inventori_api.mapper;

import org.springframework.stereotype.Component;
import com.inventory_api.inventori_api.dto.Response.CategoryResponse;
import com.inventory_api.inventori_api.dto.request.CategoryRequest;
import com.inventory_api.inventori_api.entity.Category;

@Component
public class CategoryMapper {
    public Category toEntity(CategoryRequest request){
        return new Category(
            request.name(),
            request.description()
        );
    }

    public CategoryResponse toResponse(Category category){
        return new CategoryResponse(
            category.getId(),
            category.getName(),
            category.getDescription(),
            category.isActive(),
            category.getCreatedAt()
        );
    }
}
