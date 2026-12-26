package az.itbrains.blog.controllers;

import az.itbrains.blog.dtos.category.CategoryCreateDTO;
import az.itbrains.blog.dtos.category.CategoryDTO;
import az.itbrains.blog.dtos.category.CategoryUpdateDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import az.itbrains.blog.payloads.ApiResponse;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiPayload<CategoryDTO>> create(@Validated @RequestBody CategoryCreateDTO createDTO) {
        ApiPayload<CategoryDTO> payload = categoryService.createCategory(createDTO);
        return new ResponseEntity<>(payload, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiPayload<CategoryDTO>> getById(@PathVariable Long id) {
        ApiPayload<CategoryDTO> payload = categoryService.getCategoryById(id);
        return new ResponseEntity<>(payload, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiPayload<List<CategoryDTO>>> getAll(@RequestParam(defaultValue = "1") int page,
                                                                @RequestParam(defaultValue = "10") int limit) {
        return new ResponseEntity<>(categoryService.getCategories(page, limit), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiPayload<CategoryDTO>> update(@PathVariable Long id,
                                                          @Validated @RequestBody CategoryUpdateDTO updateDTO) {
        return new ResponseEntity<>(categoryService.updateCategory(id, updateDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        return new ResponseEntity<>(categoryService.deleteCategory(id), HttpStatus.OK);
    }
}