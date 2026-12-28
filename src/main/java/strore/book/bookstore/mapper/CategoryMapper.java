package strore.book.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import strore.book.bookstore.config.MapperConfig;
import strore.book.bookstore.dto.category.CategoryDto;
import strore.book.bookstore.dto.category.CreateCategoryRequestDto;
import strore.book.bookstore.model.Category;

@Mapper(config = MapperConfig.class)
public interface CategoryMapper {
    CategoryDto toCategoryDto(Category category);

    Category toCategory(CreateCategoryRequestDto requestDto);

    Category updateCategory(CreateCategoryRequestDto requestDto, @MappingTarget Category category);
}
