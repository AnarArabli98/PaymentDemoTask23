package anararabli.service;

import anararabli.dto.UserCreateRequest;
import anararabli.dto.UserCreateResponse;
import anararabli.dto.UserRead;

public interface UserService {
    UserCreateResponse createUser(UserCreateRequest request);
    //    Optional<User> findById(Long id);
    UserRead getUserById(Long id);
    boolean existsById(Long id);
}
