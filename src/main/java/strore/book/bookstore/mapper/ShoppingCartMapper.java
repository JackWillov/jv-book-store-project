package strore.book.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import strore.book.bookstore.config.MapperConfig;
import strore.book.bookstore.dto.cart.ShoppingCartDto;
import strore.book.bookstore.model.ShoppingCart;

@Mapper(config = MapperConfig.class,
        uses = CartItemMapper.class)
public interface ShoppingCartMapper {
    @Mapping(source = "user.id", target = "userId")
    ShoppingCartDto toShoppingCartDto(ShoppingCart shoppingCart);

    ShoppingCart toShoppingCart(ShoppingCartDto shoppingCartDto);

}
