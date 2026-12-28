package strore.book.bookstore.service;

import strore.book.bookstore.dto.user.UserRegistrationRequestDto;
import strore.book.bookstore.dto.user.UserResponseDto;
import strore.book.bookstore.exception.RegistrationException;

public interface UserService {
    UserResponseDto register(UserRegistrationRequestDto requestDto) throws RegistrationException;

}
