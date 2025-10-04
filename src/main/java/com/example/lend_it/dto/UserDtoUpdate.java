package com.example.lend_it.dto;

import jakarta.validation.constraints.Email;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
/**
 * Класс Пользователь (ДТО) - отвечает за то какую информацию выводить о пользователе
 *
 * @param id - уникальный идентификатор пользователя в БД
 * @param name - имя пользователя
 * @param email - почта пользователя
 * @author Lobachev
 * @version 1.0
 */
public class UserDtoUpdate {
    private final Long id;
    private final String name;
    @Email(message = "email введен не корректно")
    private final String email;
}
