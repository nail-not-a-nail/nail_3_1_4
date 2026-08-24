package ru.nail.springboot.project231tospringboot.dto;

import ru.nail.springboot.project231tospringboot.models.Role;

public record RoleResponse(Long id, String name) {

    public static RoleResponse from(Role role) {
        return new RoleResponse(role.getId(), role.getName());
    }
}
