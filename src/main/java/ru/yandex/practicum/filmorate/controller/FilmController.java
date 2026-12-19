package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.service.FilmService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/films")
public class FilmController {
    private final FilmService service;

    public FilmController(FilmService service) {
        this.service = service;
    }

    @GetMapping
    public List<Film> getFilms() {
        log.info("Запрос списка фильмов");
        return service.getAll();
    }

    @PostMapping
    public Film createFilm(@Valid @RequestBody Film film) {
        Film created = service.create(film);
        log.info("Создан фильм: {}", created);
        return created;
    }

    @PutMapping
    public Film updateFilm(@Valid @RequestBody Film film) {
        Film updated = service.update(film);
        log.info("Обновлён фильм: {}", updated);
        return updated;
    }
}
