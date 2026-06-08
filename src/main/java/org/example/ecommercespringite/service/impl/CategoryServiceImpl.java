package org.example.ecommercespringite.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.ecommercespringite.domain.Category;
import org.example.ecommercespringite.dto.CategoryResponse;
import org.example.ecommercespringite.dto.CreateCategoryRequest;
import org.example.ecommercespringite.dto.UpdateCategoryRequest;
import org.example.ecommercespringite.mapper.CategoryMapper;
import org.example.ecommercespringite.repository.CategoryRepository;
import org.example.ecommercespringite.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public CategoryResponse createNew(CreateCategoryRequest req) {

        log.info("createNew {}", req);

        // check duplicate
        if (categoryRepository.existsByName(req.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category already exists"
            );
        }

        Category parentCategory = null;
        CategoryResponse parentCategoryResponse = null;

        // validate parent category
        if (req.parentCategoryId() != null) {
            parentCategory = categoryRepository.findById(req.parentCategoryId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Parent category not found"
                    ));

            parentCategoryResponse = CategoryResponse.builder()
                    .id(parentCategory.getId())
                    .name(parentCategory.getName())
                    .description(parentCategory.getDescription())
                    .icon(parentCategory.getIcon())
                    .isDeleted(parentCategory.getIsDeleted())
                    .build();
        }

        // create category
        Category category = new Category();
        category.setIsDeleted(false);
        category.setParentCategory(parentCategory);

        category = categoryRepository.save(category);

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .icon(category.getIcon())
                .isDeleted(category.getIsDeleted())
                .parentCategory(parentCategoryResponse)
                .build();
    }

    @Override
    public List<CategoryResponse> getAllCategories(int pageNumber, int pageSize) {
        return List.of();
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        return null;
    }

    @Override
    public List<CategoryResponse> getSubCategories(Integer id) {
        return List.of();
    }

    @Override
    public void hardDeleteCategory(Integer id) {

    }

    @Override
    public void softDeleteCategory(Integer id) {

    }

    @Override
    public CategoryResponse updateCategory(Integer id, UpdateCategoryRequest request) {
        return null;
    }
}