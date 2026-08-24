package ru.nail.springboot.project231tospringboot.service;

import ru.nail.springboot.project231tospringboot.models.User;
import java.util.List;


public interface UserService {

    List<User> getAll();

    User getId(Long id);

    User getByUsername(String username);

    void saveUser(User user);

    void deleteUser(Long id);

    void updateUser(User user);

    void createUser (User user);
}
