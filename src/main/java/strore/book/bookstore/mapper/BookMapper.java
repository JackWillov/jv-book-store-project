package strore.book.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import strore.book.bookstore.config.MapperConfig;
import strore.book.bookstore.dto.BookDto;
import strore.book.bookstore.dto.BookDtoWithoutCategoryIds;
import strore.book.bookstore.dto.CreateBookRequestDto;
import strore.book.bookstore.model.Book;

@Mapper(config = MapperConfig.class,
        uses = CategoryMapper.class)
public interface BookMapper {
    BookDto toBookDto(Book book);

    Book toBook(CreateBookRequestDto requestDto);

    Book updateBook(CreateBookRequestDto requestDto,
            @MappingTarget Book book);

    BookDtoWithoutCategoryIds toDtoWithoutCategories(Book book);

    //    @AfterMapping
    //    default void setCategoryIds(@MappingTarget BookDto bookDto, Book book) {
    //        bookDto.setCategories(book.getCategories());
    //    }
}
