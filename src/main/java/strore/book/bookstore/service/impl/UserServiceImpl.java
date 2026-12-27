package strore.book.bookstore.service.impl;

import jakarta.transaction.Transactional;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import strore.book.bookstore.dto.user.UserRegistrationRequestDto;
import strore.book.bookstore.dto.user.UserResponseDto;
import strore.book.bookstore.exception.EntityNotFoundException;
import strore.book.bookstore.exception.RegistrationException;
import strore.book.bookstore.mapper.UserMapper;
import strore.book.bookstore.model.Role;
import strore.book.bookstore.model.Role.RoleName;
import strore.book.bookstore.model.ShoppingCart;
import strore.book.bookstore.model.User;
import strore.book.bookstore.repository.RoleRepository;
import strore.book.bookstore.repository.ShoppingCartRepository;
import strore.book.bookstore.repository.UserRepository;
import strore.book.bookstore.service.UserService;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final ShoppingCartRepository shoppingCartRepository;

    @Override
    @Transactional
    public UserResponseDto register(UserRegistrationRequestDto requestDto)
            throws RegistrationException {
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new RegistrationException(
                    "User with email: " + requestDto.getEmail() + " already exists");
        }
        User user = userMapper.toUser(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        Role userRole = roleRepository.findByName(RoleName.USER)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Role" + RoleName.USER + " not found in Database"));
        user.setRoles(Set.of(userRole));
        userRepository.save(user);
        ShoppingCart cart = new ShoppingCart();
        cart.setUser(user);
        shoppingCartRepository.save(cart);
        return userMapper.toUserResponseDto(user);
    }
}
