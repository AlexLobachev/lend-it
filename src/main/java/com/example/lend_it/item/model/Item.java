package com.example.lend_it.item.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
/**
 * Класс Вещь - отвечает за хранение и получение пользователей
 *
 * @param id - уникальный идентификатор вещи в БД
 * @param name - имя вещи
 * @param description - описание вещи
 * @param available - доступность вещи
 * @param idUser - владелец вещи
 * @author Lobachev
 * @version 1.0

 */
public class Item {
    private final Long id;
    @NotBlank
    private final String name;
    @NotBlank
    private final String description;
    @NotNull(message = "поле available обязательно к заполнению")
    private final Boolean available;
    private final Long idUser;


}
