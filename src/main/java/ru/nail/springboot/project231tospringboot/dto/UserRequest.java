package ru.nail.springboot.project231tospringboot.dto;

import java.util.List;

public record UserRequest(
        String name,
        String surname,
        String password,
        List<Long> roleIds
) {
}
