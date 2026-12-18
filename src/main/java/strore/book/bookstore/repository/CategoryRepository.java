package strore.book.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import strore.book.bookstore.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
