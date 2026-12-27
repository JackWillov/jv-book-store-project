package strore.book.bookstore.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import strore.book.bookstore.dto.cart.CartItemDto;
import strore.book.bookstore.dto.cart.CreateCartItemRequestDto;
import strore.book.bookstore.dto.cart.ShoppingCartDto;
import strore.book.bookstore.dto.cart.UpdateCartItemDto;
import strore.book.bookstore.exception.EntityNotFoundException;
import strore.book.bookstore.mapper.CartItemMapper;
import strore.book.bookstore.mapper.ShoppingCartMapper;
import strore.book.bookstore.model.CartItem;
import strore.book.bookstore.model.ShoppingCart;
import strore.book.bookstore.repository.CartItemRepository;
import strore.book.bookstore.repository.ShoppingCartRepository;
import strore.book.bookstore.service.ShoppingCartService;

@Service
@RequiredArgsConstructor
public class ShoppingCartServiceImpl implements ShoppingCartService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final ShoppingCartMapper shoppingCartMapper;
    private final CartItemRepository cartItemRepository;
    private final CartItemMapper cartItemMapper;

    @Override
    @Transactional
    public ShoppingCartDto getShoppingCartByUserId(Long userId) {
        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found for userId: " + userId));
        shoppingCart.setCartItems(cartItemRepository.findAllByShoppingCartId(shoppingCart.getId()));
        return shoppingCartMapper.toShoppingCartDto(shoppingCart);
    }

    @Override
    @Transactional
    public CartItemDto createCartItem(CreateCartItemRequestDto createCartItemRequestDto,
            Long userId) {
        CartItem cartItem = cartItemMapper.toCartItem(createCartItemRequestDto);
        cartItem.setShoppingCart(getShoppingCartEntityByUserId(userId));
        cartItemRepository.save(cartItem);
        return cartItemMapper.toCartItemDto(cartItem);
    }

    @Override
    @Transactional
    public CartItemDto updateCartItem(Long id, UpdateCartItemDto cartItemDto) {
        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cart Item not found for id: " + id
                ));
        cartItem.setQuantity(cartItemDto.getQuantity());
        return cartItemMapper.toCartItemDto(cartItemRepository.save(cartItem));
    }

    @Override
    public void deleteCartItemById(Long id) {
        shoppingCartRepository.deleteById(id);
    }

    private ShoppingCart getShoppingCartEntityByUserId(Long userId) {
        return shoppingCartRepository.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found for userId: " + userId));
    }
}
