package strore.book.bookstore.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import strore.book.bookstore.dto.book.BookDto;
import strore.book.bookstore.dto.book.BookDtoWithoutCategoryIds;
import strore.book.bookstore.dto.book.CreateBookRequestDto;

public interface BookService {
    BookDto save(CreateBookRequestDto requestDto);

    Page<BookDto> findAll(Pageable pageable);

    BookDto findById(Long id);

    void deleteById(Long id);

    BookDto update(Long id, CreateBookRequestDto createBookRequestDto);

    Page<BookDtoWithoutCategoryIds> getBooksByCategoryid(Long id, Pageable pageable);
}
