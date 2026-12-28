package strore.book.bookstore.service;

import strore.book.bookstore.dto.cart.CreateCartItemRequestDto;
import strore.book.bookstore.dto.cart.ShoppingCartDto;
import strore.book.bookstore.dto.cart.UpdateCartItemDto;
import strore.book.bookstore.model.User;

public interface ShoppingCartService {

    ShoppingCartDto getShoppingCartByUserId(Long userId);

    ShoppingCartDto createCartItem(CreateCartItemRequestDto createCartItemRequestDto, Long userId);

    ShoppingCartDto updateCartItem(Long id, UpdateCartItemDto cartItemDto, Long userId);

    void deleteCartItemById(Long id, Long userId);

    void createShoppingCart(User user);
}
