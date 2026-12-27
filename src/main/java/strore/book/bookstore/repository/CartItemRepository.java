package strore.book.bookstore.repository;

import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import strore.book.bookstore.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Set<CartItem> findAllByShoppingCartId(long bookId);
}
