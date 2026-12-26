package az.itbrains.blog.controllers;

import az.itbrains.blog.dtos.comment.CommentCreateDTO;
import az.itbrains.blog.dtos.comment.CommentDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.services.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<ApiPayload<List<CommentDTO>>> getAll(@PathVariable Long postId,
                                                               @RequestParam(defaultValue = "1") int page,
                                                               @RequestParam(defaultValue = "10") int limit) {
        return new ResponseEntity<>(commentService.getComments(postId, page, limit), HttpStatus.OK);
    }

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<ApiPayload<CommentDTO>> create(@PathVariable Long postId,
                                                         @Validated @RequestBody CommentCreateDTO createDTO) {
        return new ResponseEntity<>(commentService.createComment(postId, createDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        return new ResponseEntity<>(commentService.deleteComment(id), HttpStatus.OK);
    }
}
