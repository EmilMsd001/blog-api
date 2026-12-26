package az.itbrains.blog.models;

import az.itbrains.blog.enums.PostStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "posts")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class Post extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    Category category;

    @Column(nullable = false)
    String title;

    @Column(nullable = false, unique = true)
    String slug;

    @Column(columnDefinition = "LONGTEXT", nullable = false)
    String content;

    @Column(length = 100, nullable = false)
    String authorName;

    @Column(length = 500)
    String coverImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    PostStatus status = PostStatus.DRAFT;

    @Column(nullable = false)
    int viewsCount = 0;

    Instant publishedAt;

    @ManyToMany
    @JoinTable(
            name = "post_tags",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    Set<Tag> tags = new HashSet<>();
}