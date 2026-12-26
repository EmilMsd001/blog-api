package az.itbrains.blog.dtos.comment;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CommentCreateDTO {

    @NotBlank(message = "Ad boş ola bilməz.")
    @Size(min = 2, max = 100, message = "Ad 2-100 simvol olmalıdır.")
    String authorName;

    @Email(message = "Email düzgün deyil.")
    @Size(max = 150, message = "Email maksimum 150 simvol ola bilər.")
    String authorEmail;

    @NotBlank(message = "Şərh boş ola bilməz.")
    @Size(min = 2, max = 1000, message = "Şərh 2-1000 simvol olmalıdır.")
    String content;
}
