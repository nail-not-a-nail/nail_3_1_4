package ru.nail.springboot.project231tospringboot.exception;

import java.util.List;

public record ErrorResponse(String message, List<String> details) {
    public ErrorResponse(String message) {
        this(message, null);
    }
}