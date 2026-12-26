package az.itbrains.blog.repositories;

import az.itbrains.blog.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {
    Tag findByNameIgnoreCase(String name);
    Tag findBySlug(String slug);
}