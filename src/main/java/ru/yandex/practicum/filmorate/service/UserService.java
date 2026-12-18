package ru.yandex.practicum.filmorate.service;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.storage.InMemoryUserStorage;

import java.time.LocalDate;
import java.util.List;

@Service
public class UserService {
    private final InMemoryUserStorage storage;

    public UserService(InMemoryUserStorage storage) {
        this.storage = storage;
    }

    public List<User> getAll() {
        return storage.findAll();
    }

    public User create(User user) {
        validate(user);
        user.setId(null);
        useLoginAsName(user);
        return storage.add(user);
    }

    public User update(User user) {
        validate(user);
        useLoginAsName(user);
        return storage.update(user);
    }

    private void validate(User user) {
        if (user.getEmail() != null && !user.getEmail().contains("@")) {
            throw new ValidationException("Электронная почта должна содержать @");
        }
        if (user.getLogin() != null && user.getLogin().chars().anyMatch(Character::isWhitespace)) {
            throw new ValidationException("Логин не может содержать пробелы");
        }
        if (user.getBirthday() != null && user.getBirthday().isAfter(LocalDate.now())) {
            throw new ValidationException("Дата рождения не может быть в будущем");
        }
    }

    private void useLoginAsName(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            user.setName(user.getLogin());
        }
    }
}
