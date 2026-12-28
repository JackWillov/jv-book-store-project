package strore.book.bookstore.repository;

import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import strore.book.bookstore.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Set<CartItem> findAllByShoppingCartId(long bookId);

    Optional<CartItem> findByIdAndShoppingCartId(Long id, Long shoppingCartId);

    void deleteByIdAndShoppingCartId(Long id, Long shoppingCartId);
}
