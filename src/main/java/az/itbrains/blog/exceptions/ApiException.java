package az.itbrains.blog.exceptions;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}

// 400 wrong request