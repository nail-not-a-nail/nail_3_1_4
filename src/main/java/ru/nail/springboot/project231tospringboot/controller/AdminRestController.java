package ru.nail.springboot.project231tospringboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ru.nail.springboot.project231tospringboot.dto.RoleResponse;
import ru.nail.springboot.project231tospringboot.dto.UserRequest;
import ru.nail.springboot.project231tospringboot.dto.UserResponse;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.service.RoleService;
import ru.nail.springboot.project231tospringboot.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminRestController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminRestController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping("/users")
    public List<UserResponse> getAllUsers() {
        return userService.getAll().stream()
                .map(UserResponse::from)
                .toList();
    }

    @GetMapping("/users/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        return UserResponse.from(findUser(id));
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        validateRequest(request, true);

        User user = new User();
        user.setName(request.name().trim());
        user.setSurname(request.surname().trim());
        user.setUsername(request.name().trim());
        user.setPassword(request.password());
        user.setRoles(roleService.getRolesByIds(request.roleIds()));

        userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }

    @PutMapping("/users/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UserRequest request) {
        validateRequest(request, false);
        findUser(id);

        User user = new User();
        user.setId(id);
        user.setName(request.name().trim());
        user.setSurname(request.surname().trim());
        user.setPassword(request.password());
        user.setRoles(roleService.getRolesByIds(request.roleIds()));

        userService.updateUser(user);
        return UserResponse.from(findUser(id));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        findUser(id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/roles")
    public List<RoleResponse> getAllRoles() {
        return roleService.getAll().stream()
                .map(RoleResponse::from)
                .toList();
    }

    private User findUser(Long id) {
        User user = userService.getId(id);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден: " + id);
        }
        return user;
    }

    private void validateRequest(UserRequest request, boolean passwordRequired) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Обязательно для заполнения");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Поле Имя обязательно для заполнения");
        }
        if (request.surname() == null || request.surname().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Поле Фамилия обязательно для заполнения");
        }
        if (passwordRequired && (request.password() == null || request.password().isBlank())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Поле Пароль обязательно для заполнения");
        }
        if (request.roleIds() == null || request.roleIds().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нужно выбрать хотя бы одну роль");
        }
    }
}
