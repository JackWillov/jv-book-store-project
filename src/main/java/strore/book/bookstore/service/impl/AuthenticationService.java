package strore.book.bookstore.service.impl;

import strore.book.bookstore.dto.UserLoginRequestDto;
import strore.book.bookstore.dto.UserLoginResponseDto;
import strore.book.bookstore.exception.LoginException;

public interface AuthenticationService {
    UserLoginResponseDto authenticate(UserLoginRequestDto requestDto) throws LoginException;
}
