package strore.book.bookstore.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import strore.book.bookstore.dto.cart.CreateCartItemRequestDto;
import strore.book.bookstore.dto.cart.ShoppingCartDto;
import strore.book.bookstore.dto.cart.UpdateCartItemDto;
import strore.book.bookstore.exception.EntityNotFoundException;
import strore.book.bookstore.mapper.CartItemMapper;
import strore.book.bookstore.mapper.ShoppingCartMapper;
import strore.book.bookstore.model.Book;
import strore.book.bookstore.model.CartItem;
import strore.book.bookstore.model.ShoppingCart;
import strore.book.bookstore.model.User;
import strore.book.bookstore.repository.BookRepository;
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
    private final BookRepository bookRepository;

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
    public ShoppingCartDto createCartItem(CreateCartItemRequestDto createCartItemRequestDto,
            Long userId) {
        boolean isUpdated = false;
        CartItem cartItem = cartItemMapper.toCartItem(createCartItemRequestDto);
        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found for userId: " + userId));

        Book book = bookRepository.findById(cartItem.getBook().getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Book not found for id:" + cartItem.getBook().getId()));

        for (CartItem items : shoppingCart.getCartItems()) {
            if (items.getBook().getId().equals(book.getId())) {
                items.setQuantity(items.getQuantity() + cartItem.getQuantity());
                shoppingCartRepository.save(shoppingCart);
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            cartItem.setShoppingCart(shoppingCart);
            cartItemRepository.save(cartItem);
        }

        return shoppingCartMapper.toShoppingCartDto(shoppingCart);
    }

    @Override
    @Transactional
    public ShoppingCartDto updateCartItem(Long id, UpdateCartItemDto cartItemDto, Long userId) {
        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(userId).orElseThrow(
                () -> new EntityNotFoundException(
                        "ShoppingCart not found for userId: " + userId
                )
        );
        CartItem cartItem = cartItemRepository.findByIdAndShoppingCartId(id, shoppingCart.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cart Item not found for id: " + id + " and userId: " + userId
                ));
        cartItem.setQuantity(cartItemDto.getQuantity());
        cartItemRepository.save(cartItem);
        return shoppingCartMapper.toShoppingCartDto(shoppingCart);
    }

    @Override
    public void deleteCartItemById(Long id, Long userId) {
        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(userId).orElseThrow(
                () -> new EntityNotFoundException(
                        "ShoppingCart not found for userId: " + userId
                )
        );

        cartItemRepository.deleteByIdAndShoppingCartId(id, shoppingCart.getId());
    }

    @Override
    public void createShoppingCart(User user) {
        ShoppingCart cart = new ShoppingCart();
        cart.setUser(user);
        shoppingCartRepository.save(cart);
    }

    private ShoppingCart getShoppingCartEntityByUserId(Long userId) {
        return shoppingCartRepository.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShoppingCart not found for userId: " + userId));
    }
}
