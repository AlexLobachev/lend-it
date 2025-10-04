package com.example.lend_it.user.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
/**
 * Класс Пользователь - отвечает за хранение и получение пользователей
 *
 * @param id - уникальный идентификатор пользователя в БД
 * @param name - имя пользователя
 * @param email - почта пользователя
 * @author Lobachev
 * @version 1.0
 */
public class User {
    private final Long id;
    @NotBlank (message = "Поле не может быть пустым")
    private final String name;
    @Email (message = "email введен не корректно")
    @NotBlank (message = "email обязателен для ввода")
    private final String email;

}
