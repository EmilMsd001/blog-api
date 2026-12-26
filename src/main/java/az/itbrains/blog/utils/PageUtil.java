package az.itbrains.blog.utils;

import az.itbrains.blog.payloads.PageMeta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class PageUtil {

    private static final int MAX_LIMIT = 50;

    public static Pageable createPageable(int page, int limit, Sort sort) {
        int safePage = Math.max(page, 1);
        int safeLimit = Math.min(Math.max(limit, 1), MAX_LIMIT);
        return PageRequest.of(safePage - 1, safeLimit, sort);
    }

    public static PageMeta createMeta(Page<?> result) {
        return new PageMeta(result.getNumber() + 1, result.getSize(), result.getTotalElements(), result.getTotalPages());
    }
}

