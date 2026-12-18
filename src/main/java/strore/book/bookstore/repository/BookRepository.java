package strore.book.bookstore.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import strore.book.bookstore.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    Page<Book> findAllByCategoriesId(Long categoryId, Pageable pageable);
}
