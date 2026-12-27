package strore.book.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import strore.book.bookstore.config.MapperConfig;
import strore.book.bookstore.dto.book.BookDto;
import strore.book.bookstore.dto.book.BookDtoWithoutCategoryIds;
import strore.book.bookstore.dto.book.CreateBookRequestDto;
import strore.book.bookstore.model.Book;

@Mapper(config = MapperConfig.class,
        uses = CategoryMapper.class)
public interface BookMapper {
    BookDto toBookDto(Book book);

    Book toBook(CreateBookRequestDto requestDto);

    Book updateBook(CreateBookRequestDto requestDto,
            @MappingTarget Book book);

    BookDtoWithoutCategoryIds toDtoWithoutCategories(Book book);

    @Named("bookFromId")
    default Book bookFromId(Long id) {
        if (id == null) {
            return null;
        }

        Book book = new Book();
        book.setId(id);

        return book;
    }

}
