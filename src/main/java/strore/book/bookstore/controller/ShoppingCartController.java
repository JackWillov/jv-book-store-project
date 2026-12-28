package strore.book.bookstore.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import strore.book.bookstore.dto.cart.CreateCartItemRequestDto;
import strore.book.bookstore.dto.cart.ShoppingCartDto;
import strore.book.bookstore.dto.cart.UpdateCartItemDto;
import strore.book.bookstore.model.User;
import strore.book.bookstore.service.ShoppingCartService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
@Tag(name = "Cart management", description = "Endpoints for managing shopping cart")
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;

    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @GetMapping
    @Operation(summary = "Get cart by user id", description = "Get shopping cart by user id")
    public ShoppingCartDto getShoppingCartByUserId(Authentication authentication) {
        return shoppingCartService.getShoppingCartByUserId(getUserId(authentication));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @Operation(summary = "Create cart item", description = "Create card item in shopping cart")
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingCartDto createCartItem(@RequestBody @Valid CreateCartItemRequestDto cartItemDto,
            Authentication authentication) {
        return shoppingCartService.createCartItem(cartItemDto, getUserId(authentication));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @Operation(summary = "Update cart item quantity",
            description = "Update quantity of a book in the shopping cart")
    public ShoppingCartDto updateCartItemQuantity(@PathVariable Long id,
            @RequestBody @Valid UpdateCartItemDto cartItemDto,
            Authentication authentication) {
        return shoppingCartService.updateCartItem(id, cartItemDto, getUserId(authentication));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @Operation(summary = "Delete cart item",
            description = "Delete cart item from shopping cart")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCartItem(@PathVariable Long id, Authentication authentication) {
        shoppingCartService.deleteCartItemById(id, getUserId(authentication));
    }

    private Long getUserId(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}
