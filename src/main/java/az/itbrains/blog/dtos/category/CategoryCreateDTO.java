package az.itbrains.blog.dtos.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryCreateDTO {

    @NotBlank(message = "Kateqoriya adı boş ola bilməz.")
    @Size(max = 100, message = "Kateqoriya adı maksimum 100 simvol ola bilər.")
    String name;

    @Size(max = 120, message = "Slug maksimum 120 simvol ola bilər.")
    String slug;

    String description;
}