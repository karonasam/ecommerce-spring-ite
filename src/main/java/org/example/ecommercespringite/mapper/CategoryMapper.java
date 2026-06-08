package org.example.ecommercespringite.mapper;

import org.example.ecommercespringite.domain.Category;
import org.example.ecommercespringite.dto.CategoryResponse;
import org.example.ecommercespringite.dto.CreateCategoryRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // DTO -> Entity
    Category mapCreateRequestToCategory(CreateCategoryRequest createCategoryRequest);

    // Entity -> DTO
    CategoryResponse mapCategoryToResponse(Category category);
}