package az.itbrains.blog.controllers;

import az.itbrains.blog.dtos.post.PostCreateDTO;
import az.itbrains.blog.dtos.post.PostDTO;
import az.itbrains.blog.dtos.post.PostListDTO;
import az.itbrains.blog.dtos.post.PostUpdateDTO;
import az.itbrains.blog.enums.PostStatus;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public ResponseEntity<ApiPayload<List<PostListDTO>>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(name = "category_id", required = false) Long categoryId,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) PostStatus status,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "newest") String sort) {
        return new ResponseEntity<>(
                postService.getPosts(page, limit, categoryId, tag, status, search, sort), HttpStatus.OK);
    }

    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiPayload<PostDTO>> getOne(@PathVariable String idOrSlug) {
        return new ResponseEntity<>(postService.getPost(idOrSlug), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiPayload<PostDTO>> create(@Validated @RequestBody PostCreateDTO createDTO) {
        return new ResponseEntity<>(postService.createPost(createDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiPayload<PostDTO>> update(@PathVariable Long id,
                                                      @Validated @RequestBody PostUpdateDTO updateDTO) {
        return new ResponseEntity<>(postService.updatePost(id, updateDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        return new ResponseEntity<>(postService.deletePost(id), HttpStatus.OK);
    }
}