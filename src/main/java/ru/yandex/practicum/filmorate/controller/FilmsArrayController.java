package ru.yandex.practicum.filmorate.controller;

import lombok.Getter;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.HashMap;
import java.util.Map;

@Getter
public class FilmsArrayController {
    @Getter
    static Map<Long, Film> filmsList;

    public FilmsArrayController() {
        filmsList = new HashMap<>();
    }


    public static Long nextId() {
        return filmsList.keySet().stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0) + 1;
    }

    public static void add(Film film) {
        filmsList.put(film.getId(), film);
    }

    public static boolean replace(Long id, Film film) {
        if (!filmsList.containsKey(id)) {
            return false;
        }

        filmsList.replace(id, film);
        return true;
    }
}
