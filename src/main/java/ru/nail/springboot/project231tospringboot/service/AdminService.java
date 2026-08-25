package ru.nail.springboot.project231tospringboot.service;

import org.springframework.stereotype.Service;
import ru.nail.springboot.project231tospringboot.dto.UserRequest;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.exception.UserNotFoundException;


@Service
public class AdminService {
    private final UserService userService;
    private final RoleService roleService;

    public AdminService(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    public User createUser(UserRequest request) {
        validateRequest(request, true);
        User user = new User();
        user.setName(request.name().trim());
        user.setSurname(request.surname().trim());
        user.setUsername(request.name().trim());
        user.setPassword(request.password());
        user.setRoles(roleService.getRolesByIds(request.roleIds()));
        userService.createUser(user);
        return user;
    }

    public User updateUser(Long id, UserRequest request) {
        validateRequest(request, false);
        User existing = findUserOrThrow(id);
        User user = new User();
        user.setId(id);
        user.setName(request.name().trim());
        user.setSurname(request.surname().trim());
        user.setPassword(request.password());
        user.setRoles(roleService.getRolesByIds(request.roleIds()));
        userService.updateUser(user);
        return findUserOrThrow(id);
    }

    public User findUserOrThrow(Long id) {
        User user = userService.getId(id);
        if (user == null) {
            throw new UserNotFoundException("Пользователь не найден: " + id);
        }
        return user;
    }

    private void validateRequest(UserRequest request, boolean passwordRequired) {
        // вся валидация переносится сюда
    }
}
