package strore.book.bookstore.service;

import strore.book.bookstore.dto.cart.CartItemDto;
import strore.book.bookstore.dto.cart.CreateCartItemRequestDto;
import strore.book.bookstore.dto.cart.ShoppingCartDto;
import strore.book.bookstore.dto.cart.UpdateCartItemDto;

public interface ShoppingCartService {

    ShoppingCartDto getShoppingCartByUserId(Long userId);

    CartItemDto createCartItem(CreateCartItemRequestDto createCartItemRequestDto, Long userId);

    CartItemDto updateCartItem(Long id, UpdateCartItemDto cartItemDto);

    void deleteCartItemById(Long id);
}
