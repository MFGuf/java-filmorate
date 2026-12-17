package ru.yandex.practicum.filmorate.controller;

import lombok.Getter;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.ArrayList;
import java.util.List;

@Getter
public class FilmsArrayController {
    @Getter
    static List<Film> filmsList;

    public FilmsArrayController() {
        filmsList = new ArrayList<>();
    }

    public static int nextId() {
        return filmsList.stream()
                .mapToInt(film -> film.getId())
                .max()
                .orElse(0);
    }

    public static void add(Film film) {
        filmsList.add(film);
    }
}
