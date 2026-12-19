package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.service.UserService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getUsers() {
        log.info("Запрос списка пользователей");
        return service.getAll();
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        User created = service.create(user);
        log.info("Создан пользователь: {}", created);
        return created;
    }

    @PutMapping
    public User updateUser(@Valid @RequestBody User user) {
        User updated = service.update(user);
        log.info("Обновлён пользователь: {}", updated);
        return updated;
    }
}
