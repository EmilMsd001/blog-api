package az.itbrains.blog.services.impls;

import az.itbrains.blog.dtos.category.CategoryCreateDTO;
import az.itbrains.blog.dtos.category.CategoryDTO;
import az.itbrains.blog.dtos.category.CategoryUpdateDTO;
import az.itbrains.blog.exceptions.ConflictException;
import az.itbrains.blog.exceptions.ResourceNotFoundException;
import az.itbrains.blog.models.Category;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.repositories.CategoryRepository;
import az.itbrains.blog.services.CategoryService;
import az.itbrains.blog.utils.PageUtil;
import az.itbrains.blog.utils.SlugUtil;
import az.itbrains.blog.utils.TextUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import az.itbrains.blog.repositories.PostRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    private final PostRepository postRepository;

    @Override
    public ApiPayload<List<CategoryDTO>> getCategories(int page, int limit) {
        Page<Category> result = categoryRepository.findAll(PageUtil.createPageable(page, limit, Sort.by("id")));
        List<CategoryDTO> categories = result.getContent().stream().map(this::toDTO).toList();
        return new ApiPayload<>(true, categories, PageUtil.createMeta(result));
    }

    @Override
    public ApiPayload<CategoryDTO> getCategoryById(Long id) {
        return new ApiPayload<>(true, toDTO(findCategory(id)));
    }

    @Override
    public ApiPayload<CategoryDTO> createCategory(CategoryCreateDTO createDTO) {
        String name = TextUtil.cleanText(createDTO.getName(), 1, 100);
        String slug = SlugUtil.createSlug(createDTO.getSlug(), name);
        checkUnique(name, slug, null);

        Category category = new Category();
        category.setName(name);
        category.setSlug(slug);
        category.setDescription(cleanDescription(createDTO.getDescription()));
        categoryRepository.save(category);
        return new ApiPayload<>(true, toDTO(category));
    }

    @Override
    public ApiPayload<CategoryDTO> updateCategory(Long id, CategoryUpdateDTO updateDTO) {
        Category category = findCategory(id);
        String name = TextUtil.cleanText(updateDTO.getName(), 1, 100);
        // Keep the old slug when a new one is not sent
        String slug = SlugUtil.createSlug(updateDTO.getSlug(), category.getSlug());
        checkUnique(name, slug, id);

        category.setName(name);
        category.setSlug(slug);
        category.setDescription(cleanDescription(updateDTO.getDescription()));
        Category saved = categoryRepository.save(category);
        return new ApiPayload<>(true, toDTO(saved));
    }

    @Override
    public ApiResponse deleteCategory(Long id) {
        Category category = findCategory(id);
        if (postRepository.countByCategoryId(id) > 0) {
            throw new ConflictException("Bu kateqoriyada məqalə var, silmək olmaz.");
        }
        categoryRepository.delete(category);
        return new ApiResponse(true, "Kateqoriya silindi.");
    }

    private Category findCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kateqoriya", id));
    }

    private String cleanDescription(String description) {
        return description == null ? null : TextUtil.cleanText(description, 0, 5000);
    }

    private void checkUnique(String name, String slug, Long currentId) {
        Category sameName = categoryRepository.findByNameIgnoreCase(name);
        if (sameName != null && !sameName.getId().equals(currentId)) {
            throw new ConflictException("Bu adda kateqoriya artıq mövcuddur.");
        }
        Category sameSlug = categoryRepository.findBySlug(slug);
        if (sameSlug != null && !sameSlug.getId().equals(currentId)) {
            throw new ConflictException("Bu slug artıq istifadə olunur.");
        }
    }

    private CategoryDTO toDTO(Category category) {
        CategoryDTO categoryDTO = modelMapper.map(category, CategoryDTO.class);
        categoryDTO.setPostsCount(postRepository.countByCategoryId(category.getId()));
        return categoryDTO;
    }
}