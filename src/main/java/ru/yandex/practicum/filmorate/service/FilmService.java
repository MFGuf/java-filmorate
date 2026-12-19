package ru.yandex.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.ValidationDescriptionException;
import ru.yandex.practicum.filmorate.exception.ValidationDurationException;
import ru.yandex.practicum.filmorate.exception.ValidationLocalDateException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.storage.InMemoryFilmStorage;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
public class FilmService {
    private static final LocalDate MIN_RELEASE_DATE = LocalDate.of(1895, 12, 28);
    private static final int MAX_DESCRIPTION_LENGTH = 200;

    private final InMemoryFilmStorage storage;

    public FilmService(InMemoryFilmStorage storage) {
        this.storage = storage;
    }

    public List<Film> getAll() {
        return storage.findAll();
    }

    public Film create(Film film) {
        validate(film);
        film.setId(null);
        return storage.add(film);
    }

    public Film update(Film film) {
        validate(film);
        return storage.update(film);
    }

    private void validate(Film film) {
        if (film.getDescription() != null && film.getDescription().length() > MAX_DESCRIPTION_LENGTH) {
            log.warn("Описание фильма длиннее 200 символов");
            throw new ValidationDescriptionException("Описание не может быть более 200 символов");
        }
        if (film.getReleaseDate() != null && film.getReleaseDate().isBefore(MIN_RELEASE_DATE)) {
            log.warn("Дата выхода фильма раньше 28 декабря 1895 года");
            throw new ValidationLocalDateException("Дата выхода фильма не может быть раньше 28 декабря 1895 года");
        }
        if (film.getDuration() != null && film.getDuration() <= 0) {
            log.warn("Продолжительность фильма не положительна");
            throw new ValidationDurationException("Продолжительность фильма должна быть положительным числом");
        }
    }
}
