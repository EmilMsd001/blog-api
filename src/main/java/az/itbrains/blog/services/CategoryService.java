package az.itbrains.blog.services;

import az.itbrains.blog.dtos.category.CategoryCreateDTO;
import az.itbrains.blog.dtos.category.CategoryDTO;
import az.itbrains.blog.dtos.category.CategoryUpdateDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;

import java.util.List;

public interface CategoryService {
    ApiPayload<List<CategoryDTO>> getCategories(int page, int limit);
    ApiPayload<CategoryDTO> getCategoryById(Long id);
    ApiPayload<CategoryDTO> createCategory(CategoryCreateDTO createDTO);
    ApiPayload<CategoryDTO> updateCategory(Long id, CategoryUpdateDTO updateDTO);
    ApiResponse deleteCategory(Long id);
}