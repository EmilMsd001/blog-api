package az.itbrains.blog.services;

import az.itbrains.blog.dtos.comment.CommentCreateDTO;
import az.itbrains.blog.dtos.comment.CommentDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;

import java.util.List;

public interface CommentService {
    ApiPayload<List<CommentDTO>> getComments(Long postId, int page, int limit);
    ApiPayload<CommentDTO> createComment(Long postId, CommentCreateDTO createDTO);
    ApiResponse deleteComment(Long id);
}
