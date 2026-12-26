package az.itbrains.blog.dtos.tag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TagCreateDTO {

    @NotBlank(message = "Teq adı boş ola bilməz.")
    @Size(max = 50, message = "Teq adı maksimum 50 simvol ola bilər.")
    String name;

    @Size(max = 60, message = "Slug maksimum 60 simvol ola bilər.")
    String slug;
}