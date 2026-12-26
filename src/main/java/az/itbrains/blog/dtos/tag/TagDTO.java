package az.itbrains.blog.dtos.tag;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TagDTO {
    Long id;
    String name;
    String slug;
}