package az.itbrains.blog.dtos.post;

import az.itbrains.blog.enums.PostStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostUpdateDTO {

    @NotNull(message = "Kateqoriya seçilməlidir.")
    Long categoryId;

    @NotBlank(message = "Başlıq sahəsi boş ola bilməz.")
    @Size(min = 3, max = 255, message = "Başlıq 3-255 simvol olmalıdır.")
    String title;

    @Size(max = 255, message = "Slug maksimum 255 simvol ola bilər.")
    String slug;

    @NotBlank(message = "Məzmun boş ola bilməz.")
    String content;

    @NotBlank(message = "Müəllif adı boş ola bilməz.")
    @Size(max = 100, message = "Müəllif adı maksimum 100 simvol ola bilər.")
    String authorName;

    @Size(max = 500, message = "Şəkil linki maksimum 500 simvol ola bilər.")
    @Pattern(regexp = "^https?://[^\\s<>\"']+$", message = "Şəkil linki düzgün http:// və ya https:// ünvanı olmalıdır.")
    String coverImageUrl;

    PostStatus status;

    List<@NotNull(message = "Teq id-si boş ola bilməz.") Long> tagIds;
}