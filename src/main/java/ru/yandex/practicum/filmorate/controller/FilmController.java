package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.exception.ValidationDescriptionException;
import ru.yandex.practicum.filmorate.exception.ValidationDurationException;
import ru.yandex.practicum.filmorate.exception.ValidationLocalDateException;
import ru.yandex.practicum.filmorate.model.Film;

import java.time.LocalDate;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/filmorate")
public class FilmController {
    final FilmsArrayController filmsArrayController = new FilmsArrayController();
    private static final LocalDate MIN_RELEASE_DATE = LocalDate.of(1895, 12, 28);

    @GetMapping("/films")
    public Map<Long, Film> getFilms() {
        log.info("Все фильмы показаны");
        return filmsArrayController.getFilmsList();
    }

    @PostMapping("/films")
    public String postFilm(@Valid @RequestBody Film film) {
        if (film.getDescription().length() > 200) {
            log.warn("Описание больше 200 символов");
            throw new ValidationDescriptionException("Описание не может быть более 200 символов");
        }
        if (film.getReleaseDate().isBefore(MIN_RELEASE_DATE)) {
            log.warn("Дата выхода фильма раньше 28 декабря 1895 года");
            throw new ValidationLocalDateException("Дата выхода фильма не может быть раньше 28 декабря 1895 года");
        }
        if (film.getDuration().isNegative() || film.getDuration().isZero()) {
            log.warn("Некорректная продолжительность фильма");
            throw new ValidationDurationException("Продолжительность фильма должна быть положительным числом");
        }

        Film newFilm = new Film(
                filmsArrayController.nextId(),
                film.getName(),
                film.getDescription(),
                film.getReleaseDate(),
                film.getDuration()
        );
        filmsArrayController.add(newFilm);
        log.info("Фильм добавлен: {}", newFilm);
        return "Успешно добавлен фильм: " + newFilm;
    }

    @PutMapping("/films/{id}")
    public String putFilm(@PathVariable Long id, @Valid @RequestBody Film film) throws NotFoundException {
        Film newFilm = new Film(
                id,
                film.getName(),
                film.getDescription(),
                film.getReleaseDate(),
                film.getDuration()
        );

        if (film.getDescription().length() > 200) {
            log.warn("Описание больше 200 символов");
            throw new ValidationDescriptionException("Описание не может быть более 200 символов");
        }
        if (film.getReleaseDate().isBefore(MIN_RELEASE_DATE)) {
            log.warn("Дата выхода фильма раньше 28 декабря 1895 года");
            throw new ValidationLocalDateException("Дата выхода фильма не может быть раньше 28 декабря 1895 года");
        }
        if (film.getDuration().isNegative() || film.getDuration().isZero()) {
            log.warn("Некорректная продолжительность фильма");
            throw new ValidationDurationException("Продолжительность фильма должна быть положительным числом");
        }

        if (filmsArrayController.replace(id, newFilm)) {
            log.info("Фильм: {} успешно обновлен", filmsArrayController.getFilmsList().get(id));
            return "Фильм: " + filmsArrayController.getFilmsList().get(id) + " успешно обновлен";
        } else {
            log.warn("Фильм с id={} не найден", id);
            throw new NotFoundException("Фильм с таким id не найден.");
        }
    }
}
