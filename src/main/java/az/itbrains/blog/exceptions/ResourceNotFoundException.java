package az.itbrains.blog.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, Object id) {
        super(String.format("%s tapılmadı: %s", resource, id));
    }
}

// 404 not found