package strore.book.bookstore.service;

import strore.book.bookstore.dto.CartItemDto;
import strore.book.bookstore.dto.CreateCartItemRequestDto;
import strore.book.bookstore.dto.ShoppingCartDto;
import strore.book.bookstore.dto.UpdateCartItemDto;

public interface ShoppingCartService {

    ShoppingCartDto getShoppingCartByUserId(Long userId);

    CartItemDto createCartItem(CreateCartItemRequestDto createCartItemRequestDto, Long userId);

    CartItemDto updateCartItem(Long id, UpdateCartItemDto cartItemDto);

    void deleteCartItemById(Long id);
}
