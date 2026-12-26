package az.itbrains.blog.repositories;

import az.itbrains.blog.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import az.itbrains.blog.enums.PostStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostRepository extends JpaRepository<Post, Long> {
    Post findBySlug(String slug);

    long countByCategoryId(Long categoryId);

    @Modifying
    @Query("update Post p set p.viewsCount = p.viewsCount + 1 where p.id = :id")
    void increaseViews(Long id);

    @Modifying
    @Query(value = "delete from post_tags where tag_id = :tagId", nativeQuery = true)
    void removeTagFromPosts(Long tagId);

    @Query("""
            select p from Post p
            where (:categoryId is null or p.category.id = :categoryId)
              and (:status is null or p.status = :status)
              and (:tag is null or exists (select t.id from p.tags t where t.slug = :tag))
              and (:search is null
                   or locate(lower(:search), lower(p.title)) > 0
                   or locate(lower(:search), lower(p.content)) > 0)
            """)
    Page<Post> searchPosts(Long categoryId, String tag, PostStatus status, String search, Pageable pageable);
}