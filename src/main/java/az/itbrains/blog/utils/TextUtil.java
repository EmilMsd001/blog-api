package az.itbrains.blog.utils;

import az.itbrains.blog.exceptions.ApiException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;

public class TextUtil {

    // Removes all HTML tags, for titles, names and comments
    public static String cleanText(String text, int min, int max) {
        String result = clean(text, Safelist.none()).replace("&amp;", "&").trim();
        if (result.length() < min || result.length() > max) {
            throw new ApiException("Mətnin uzunluğu " + min + "-" + max + " simvol olmalıdır (HTML teqləri sayılmır).");
        }
        return result;
    }

    // Keeps safe tags like <b> and <a>, removes <script> and similar
    public static String cleanHtml(String html) {
        String result = clean(html, Safelist.relaxed());
        if (result.isBlank()) {
            throw new ApiException("Məzmun boş ola bilməz.");
        }
        return result;
    }

    private static String clean(String text, Safelist allowedTags) {
        Document.OutputSettings settings = new Document.OutputSettings().prettyPrint(false);
        // "<" stays escaped, ">" is safe alone and Markdown needs it for quotes
        return Jsoup.clean(text, "", allowedTags, settings).replace("&gt;", ">");
    }
}
