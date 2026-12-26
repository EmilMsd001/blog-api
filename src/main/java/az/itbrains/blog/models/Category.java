package az.itbrains.blog.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Entity
@Table(name = "categories")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class Category extends BaseEntity {

    @Column(length = 100, nullable = false, unique = true)
    String name;

    @Column(length = 120, nullable = false, unique = true)
    String slug; //url ucun ad

    @Column(columnDefinition = "TEXT")
    String description;
}