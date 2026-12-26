package az.itbrains.blog.dtos.category;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryDTO {
    Long id;
    String name;
    String slug;
    String description;
    long postsCount; // meaqele sayi
    Instant createdAt;
    Instant updatedAt;
}
