package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class User {
    @NotNull
    private final int id;
    @NotBlank
    private final String email;
    @NotBlank
    private final String login;
    @NotBlank
    private final String name;
    @NotNull
    private final LocalDate birthgay;
}
