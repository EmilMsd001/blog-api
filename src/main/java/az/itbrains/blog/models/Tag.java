package az.itbrains.blog.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Entity
@Table(name = "tags")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class Tag extends BaseEntity {

    @Column(length = 50, nullable = false, unique = true)
    String name;

    @Column(length = 60, nullable = false, unique = true)
    String slug;
}