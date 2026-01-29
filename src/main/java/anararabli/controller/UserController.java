package anararabli.controller;

import anararabli.dto.UserCreateRequest;
import anararabli.dto.UserCreateResponse;
import anararabli.dto.UserRead;
import anararabli.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserCreateResponse> createUser(@RequestBody UserCreateRequest userCreateRequest)
    {
        UserCreateResponse userCreateResponse = userService.createUser(userCreateRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userCreateResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRead> getUserById(@PathVariable Long id)
    {
        UserRead userRead = userService.getUserById(id);
        return ResponseEntity.ok(userRead);
    }

    @GetMapping
    public boolean existsById(@RequestParam Long id)
    {
        return userService.existsById(id);
    }
}
