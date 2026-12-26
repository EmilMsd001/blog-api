package az.itbrains.blog.utils;

import az.itbrains.blog.exceptions.ApiException;

import java.text.Normalizer;
import java.util.Locale;

public class SlugUtil {

    public static String createSlug(String slug, String name) {
        String source = (slug == null || slug.isBlank()) ? name : slug;
        String result = toSlug(source);
        if (result.isEmpty()) {
            throw new ApiException("Slug yaratmaq mümkün olmadı.");
        }
        return result;
    }

    public static String toSlug(String text) {
        String slug = text.toLowerCase(Locale.ROOT)
                .replace("ə", "e")
                .replace("ı", "i");
        slug = Normalizer.normalize(slug, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return slug.replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }
}

// Java Dərsləri → java-dersleri