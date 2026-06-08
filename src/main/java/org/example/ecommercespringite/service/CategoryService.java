package org.example.ecommercespringite.service;

import org.example.ecommercespringite.dto.CategoryResponse;
import org.example.ecommercespringite.dto.CreateCategoryRequest;
import org.example.ecommercespringite.dto.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse createNew(CreateCategoryRequest createCategoryRequest);
    List<CategoryResponse> getAllCategories(int pageNumber, int pageSize);

    CategoryResponse getCategoryById(Integer id);

    List<CategoryResponse> getSubCategories(Integer id);

    void hardDeleteCategory(Integer id);

    void softDeleteCategory(Integer id);

    CategoryResponse updateCategory(Integer id, UpdateCategoryRequest request);
}
