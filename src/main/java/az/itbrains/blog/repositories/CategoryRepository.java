package az.itbrains.blog.repositories;

import az.itbrains.blog.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Category findByNameIgnoreCase(String name);
    Category findBySlug(String slug);

}
