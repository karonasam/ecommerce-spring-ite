package org.example.ecommercespringite.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommercespringite.dto.CategoryResponse;
import org.example.ecommercespringite.dto.CreateCategoryRequest;
import org.example.ecommercespringite.dto.UpdateCategoryRequest;
import org.example.ecommercespringite.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryResponse createNew(
            @Valid @RequestBody CreateCategoryRequest createCategoryRequest) {

        return categoryService.createNew(createCategoryRequest);
    }

        // GET all categories (pagination)
        @GetMapping
        public ResponseEntity<?> getAllCategories(
                @RequestParam(defaultValue = "0") int pageNumber,
                @RequestParam(defaultValue = "25") int pageSize
        ) {
            return ResponseEntity.ok(
                    categoryService.getAllCategories(pageNumber, pageSize)
            );
        }

        // GET category by ID
        @GetMapping("/{id}")
        public ResponseEntity<?> getCategoryById(@PathVariable Integer id) {
            return ResponseEntity.ok(categoryService.getCategoryById(id));
        }

        // GET subcategories by category ID
        @GetMapping("/{id}/subcategories")
        public ResponseEntity<?> getSubCategories(@PathVariable Integer id) {
            return ResponseEntity.ok(categoryService.getSubCategories(id));
        }

        // DELETE (hard delete)
        @DeleteMapping("/{id}")
        public ResponseEntity<?> hardDeleteCategory(@PathVariable Integer id) {
            categoryService.hardDeleteCategory(id);
            return ResponseEntity.noContent().build();
        }

        // PUT (soft delete)
        @PutMapping("/{id}")
        public ResponseEntity<?> softDeleteCategory(@PathVariable Integer id) {
            categoryService.softDeleteCategory(id);
            return ResponseEntity.ok("Category soft deleted successfully");
        }

        // PATCH (update category)
        @PatchMapping("/{id}")
        public ResponseEntity<?> updateCategory(
                @PathVariable Integer id,
                @RequestBody UpdateCategoryRequest request
        ) {
            return ResponseEntity.ok(
                    categoryService.updateCategory(id, request)
            );
        }
    }
