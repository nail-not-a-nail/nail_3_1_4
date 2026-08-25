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
import ru.nail.springboot.project231tospringboot.service.AdminService;
import ru.nail.springboot.project231tospringboot.service.RoleService;
import ru.nail.springboot.project231tospringboot.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminRestController {
    private final AdminService adminService;
    private final UserService userService;
    private final RoleService roleService;

    public AdminRestController(AdminService adminService, UserService userService, RoleService roleService) {
        this.adminService = adminService;
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(
                userService.getAll().stream()
                        .map(UserResponse::from)
                        .toList()
        );
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        User user = adminService.findUserOrThrow(id);
        return ResponseEntity.ok(UserResponse.from(user));
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        User user = adminService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(UserResponse.from(user));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequest request) {
        User user = adminService.updateUser(id, request);
        return ResponseEntity.ok(UserResponse.from(user));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        adminService.findUserOrThrow(id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/roles")
    public ResponseEntity<List<RoleResponse>> getAllRoles() {
        return ResponseEntity.ok(
                roleService.getAll().stream()
                        .map(RoleResponse::from)
                        .toList()
        );
    }
}
