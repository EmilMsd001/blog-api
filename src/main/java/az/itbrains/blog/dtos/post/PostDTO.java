package az.itbrains.blog.dtos.post;

import az.itbrains.blog.dtos.category.CategoryShortDTO;
import az.itbrains.blog.dtos.tag.TagDTO;
import az.itbrains.blog.enums.PostStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostDTO {
    Long id;
    String title;
    String slug;
    String content;
    String authorName;
    String coverImageUrl;
    PostStatus status;
    int viewsCount;
    Instant publishedAt;
    CategoryShortDTO category;
    List<TagDTO> tags;
    Instant createdAt;
    Instant updatedAt;
}