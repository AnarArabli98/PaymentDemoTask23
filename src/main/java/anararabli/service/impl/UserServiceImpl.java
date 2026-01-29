package anararabli.service.impl;

import anararabli.dto.UserCreateRequest;
import anararabli.dto.UserCreateResponse;
import anararabli.dto.UserRead;
import anararabli.entity.User;
import anararabli.exception.InsufficientBalanceException;
import anararabli.exception.UserNotFoundException;
import anararabli.repository.UserRepository;
import anararabli.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl (UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserCreateResponse createUser(UserCreateRequest request) {
        if (request.getBalance().compareTo(BigDecimal.ZERO) < 0){
            throw new InsufficientBalanceException();
        }
        User user = new User();
        user.setFullName(request.getFullName());
        user.setBalance(request.getBalance());

        User savedUser = userRepository.save(user);

        return new UserCreateResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getBalance()
        );

    }

    @Override
    @Transactional(readOnly = true)
    public UserRead getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserRead::toDto)
                .orElseThrow(()-> new UserNotFoundException(id));
    }

    @Override
    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }
}
