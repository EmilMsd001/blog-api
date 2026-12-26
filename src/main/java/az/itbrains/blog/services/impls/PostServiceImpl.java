package az.itbrains.blog.services.impls;

import az.itbrains.blog.dtos.post.PostCreateDTO;
import az.itbrains.blog.dtos.post.PostDTO;
import az.itbrains.blog.dtos.post.PostUpdateDTO;
import az.itbrains.blog.enums.PostStatus;
import az.itbrains.blog.exceptions.ApiException;
import az.itbrains.blog.exceptions.ConflictException;
import az.itbrains.blog.exceptions.ResourceNotFoundException;
import az.itbrains.blog.models.Category;
import az.itbrains.blog.models.Post;
import az.itbrains.blog.models.Tag;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.repositories.CategoryRepository;
import az.itbrains.blog.repositories.PostRepository;
import az.itbrains.blog.repositories.TagRepository;
import az.itbrains.blog.services.PostService;
import az.itbrains.blog.utils.SlugUtil;
import az.itbrains.blog.utils.TextUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import az.itbrains.blog.dtos.post.PostListDTO;
import az.itbrains.blog.utils.PageUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional(readOnly = true)
    public ApiPayload<List<PostListDTO>> getPosts(int page, int limit, Long categoryId, String tag,
                                                  PostStatus status, String search, String sort) {
        Page<Post> result = postRepository.searchPosts(
                categoryId, emptyToNull(tag), status, emptyToNull(search),
                PageUtil.createPageable(page, limit, createSort(sort)));
        List<PostListDTO> posts = result.getContent().stream()
                .map(post -> modelMapper.map(post, PostListDTO.class)).toList();
        return new ApiPayload<>(true, posts, PageUtil.createMeta(result));
    }

    @Override
    @Transactional
    public ApiPayload<PostDTO> getPost(String idOrSlug) {
        Post post = findByIdOrSlug(idOrSlug);
        postRepository.increaseViews(post.getId());

        PostDTO postDTO = toDTO(post);
        postDTO.setViewsCount(post.getViewsCount() + 1);
        return new ApiPayload<>(true, postDTO);
    }

    @Override
    @Transactional
    public ApiPayload<PostDTO> createPost(PostCreateDTO createDTO) {
        Post post = new Post();
        post.setCategory(findCategory(createDTO.getCategoryId()));
        post.setTags(findTags(createDTO.getTagIds()));
        post.setTitle(TextUtil.cleanText(createDTO.getTitle(), 3, 255));
        post.setSlug(createUniqueSlug(post.getTitle()));
        post.setContent(TextUtil.cleanHtml(createDTO.getContent()));
        post.setAuthorName(TextUtil.cleanText(createDTO.getAuthorName(), 1, 100));
        post.setCoverImageUrl(createDTO.getCoverImageUrl());
        changeStatus(post, createDTO.getStatus());
        postRepository.save(post);
        return new ApiPayload<>(true, toDTO(post));
    }

    @Override
    @Transactional
    public ApiPayload<PostDTO> updatePost(Long id, PostUpdateDTO updateDTO) {
        Post post = findPost(id);
        Category category = findCategory(updateDTO.getCategoryId());

        String slug = SlugUtil.createSlug(updateDTO.getSlug(), post.getSlug());
        Post sameSlug = postRepository.findBySlug(slug);
        if (sameSlug != null && !sameSlug.getId().equals(id)) {
            throw new ConflictException("Bu slug artıq istifadə olunur.");
        }

        if (updateDTO.getTagIds() != null) {
            post.setTags(findTags(updateDTO.getTagIds()));
        }
        post.setCategory(category);
        post.setTitle(TextUtil.cleanText(updateDTO.getTitle(), 3, 255));
        post.setSlug(slug);
        post.setContent(TextUtil.cleanHtml(updateDTO.getContent()));
        post.setAuthorName(TextUtil.cleanText(updateDTO.getAuthorName(), 1, 100));
        post.setCoverImageUrl(updateDTO.getCoverImageUrl());
        changeStatus(post, updateDTO.getStatus());
        postRepository.saveAndFlush(post);
        return new ApiPayload<>(true, toDTO(post));
    }

    @Override
    @Transactional
    public ApiResponse deletePost(Long id) {
        postRepository.delete(findPost(id));
        return new ApiResponse(true, "Məqalə silindi.");
    }

    private Sort createSort(String sort) {
        return switch (sort) {
            case "newest" -> Sort.by("createdAt", "id").descending();
            case "popular" -> Sort.by("viewsCount", "id").descending();
            default -> throw new ApiException("sort yalnız newest və ya popular ola bilər.");
        };
    }

    private String emptyToNull(String text) {
        return (text == null || text.isBlank()) ? null : text.trim();
    }

    private Post findPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Məqalə", id));
    }

    private Post findByIdOrSlug(String idOrSlug) {
        Post post = null;
        if (idOrSlug.matches("\\d{1,18}")) {
            post = postRepository.findById(Long.valueOf(idOrSlug)).orElse(null);
        }
        if (post == null) {
            post = postRepository.findBySlug(idOrSlug);
        }
        if (post == null) {
            throw new ResourceNotFoundException("Məqalə", idOrSlug);
        }
        return post;
    }

    private Category findCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kateqoriya", id));
    }

    private Set<Tag> findTags(List<Long> tagIds) {
        if (tagIds == null || tagIds.isEmpty()) {
            return new HashSet<>();
        }
        Set<Long> uniqueIds = new HashSet<>(tagIds);
        List<Tag> tags = tagRepository.findAllById(uniqueIds);
        if (tags.size() != uniqueIds.size()) {
            throw new ApiException("Göndərilən teqlərdən biri mövcud deyil.");
        }
        return new HashSet<>(tags);
    }

    private String createUniqueSlug(String title) {
        String base = SlugUtil.createSlug(null, title);
        if (base.length() > 240) {
            base = base.substring(0, 240);
        }
        String slug = base;
        int number = 2;
        while (postRepository.findBySlug(slug) != null) {
            slug = base + "-" + number;
            number++;
        }
        return slug;
    }

    private void changeStatus(Post post, PostStatus status) {
        if (status != null) {
            post.setStatus(status);
        }
        if (post.getStatus() == PostStatus.PUBLISHED && post.getPublishedAt() == null) {
            post.setPublishedAt(Instant.now());
        }
    }

    private PostDTO toDTO(Post post) {
        return modelMapper.map(post, PostDTO.class);
    }
}