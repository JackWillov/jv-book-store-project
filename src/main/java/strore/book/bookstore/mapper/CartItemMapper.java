package strore.book.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import strore.book.bookstore.config.MapperConfig;
import strore.book.bookstore.dto.cart.CartItemDto;
import strore.book.bookstore.dto.cart.CreateCartItemRequestDto;
import strore.book.bookstore.dto.cart.UpdateCartItemDto;
import strore.book.bookstore.model.CartItem;

@Mapper(config = MapperConfig.class,
        uses = BookMapper.class)
public interface CartItemMapper {
    @Mapping(source = "book.id", target = "bookId")
    @Mapping(source = "book.title", target = "bookTitle")
    CartItemDto toCartItemDto(CartItem cartItem);

    @Mapping(
            source = "bookId",
            target = "book",
            qualifiedByName = "bookFromId"
    )
    CartItem toCartItem(CreateCartItemRequestDto requestDto);

    CartItem updateCartItem(UpdateCartItemDto requestDto, @MappingTarget CartItem cartItem);
}
