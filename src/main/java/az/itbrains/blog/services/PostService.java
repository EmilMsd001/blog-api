package az.itbrains.blog.services;

import az.itbrains.blog.dtos.post.PostCreateDTO;
import az.itbrains.blog.dtos.post.PostDTO;
import az.itbrains.blog.dtos.post.PostUpdateDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.dtos.post.PostListDTO;
import az.itbrains.blog.enums.PostStatus;
import java.util.List;

public interface PostService {
    ApiPayload<PostDTO> getPost(String idOrSlug);
    ApiPayload<PostDTO> createPost(PostCreateDTO createDTO);
    ApiPayload<PostDTO> updatePost(Long id, PostUpdateDTO updateDTO);
    ApiResponse deletePost(Long id);
    ApiPayload<List<PostListDTO>> getPosts(int page, int limit, Long categoryId, String tag, PostStatus status, String search, String sort);
}
