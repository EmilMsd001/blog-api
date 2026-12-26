package az.itbrains.blog.payloads;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ApiPayload<T> {
    boolean success;
    T data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    PageMeta meta; // nece sehife umumi netice

    public ApiPayload(boolean success, T data) {
        this.success = success;
        this.data = data;
    }
}
