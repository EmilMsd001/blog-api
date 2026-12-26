package az.itbrains.blog.services.impls;

import az.itbrains.blog.dtos.comment.CommentCreateDTO;
import az.itbrains.blog.dtos.comment.CommentDTO;
import az.itbrains.blog.enums.PostStatus;
import az.itbrains.blog.exceptions.ApiException;
import az.itbrains.blog.exceptions.ResourceNotFoundException;
import az.itbrains.blog.models.Comment;
import az.itbrains.blog.models.Post;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.repositories.CommentRepository;
import az.itbrains.blog.repositories.PostRepository;
import az.itbrains.blog.services.CommentService;
import az.itbrains.blog.utils.PageUtil;
import az.itbrains.blog.utils.TextUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiPayload<List<CommentDTO>> getComments(Long postId, int page, int limit) {
        findPost(postId);
        Sort newestFirst = Sort.by("createdAt", "id").descending();
        Page<Comment> result = commentRepository.findByPostId(postId, PageUtil.createPageable(page, limit, newestFirst));
        List<CommentDTO> comments = result.getContent().stream()
                .map(comment -> modelMapper.map(comment, CommentDTO.class)).toList();
        return new ApiPayload<>(true, comments, PageUtil.createMeta(result));
    }

    @Override
    public ApiPayload<CommentDTO> createComment(Long postId, CommentCreateDTO createDTO) {
        Post post = findPost(postId);
        if (post.getStatus() != PostStatus.PUBLISHED) {
            throw new ApiException("Yalnız dərc olunmuş məqaləyə şərh yazmaq olar.");
        }

        Comment comment = new Comment();
        comment.setPost(post);
        comment.setAuthorName(TextUtil.cleanText(createDTO.getAuthorName(), 2, 100));
        comment.setAuthorEmail(createDTO.getAuthorEmail());
        comment.setContent(TextUtil.cleanText(createDTO.getContent(), 2, 1000));
        commentRepository.save(comment);
        return new ApiPayload<>(true, modelMapper.map(comment, CommentDTO.class));
    }

    @Override
    public ApiResponse deleteComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Şərh", id));
        commentRepository.delete(comment);
        return new ApiResponse(true, "Şərh silindi.");
    }

    private Post findPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Məqalə", id));
    }
}
