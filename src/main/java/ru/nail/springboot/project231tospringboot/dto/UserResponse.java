package ru.nail.springboot.project231tospringboot.dto;

import ru.nail.springboot.project231tospringboot.models.User;

import java.util.Comparator;
import java.util.List;

public record UserResponse(
        Long id,
        String name,
        String surname,
        String username,
        List<RoleResponse> roles
) {

    public static UserResponse from(User user) {
        List<RoleResponse> roles = user.getRoles().stream()
                .sorted(Comparator.comparing(role -> role.getId() == null ? Long.MAX_VALUE : role.getId()))
                .map(RoleResponse::from)
                .toList();

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getSurname(),
                user.getUsername(),
                roles
        );
    }
}
