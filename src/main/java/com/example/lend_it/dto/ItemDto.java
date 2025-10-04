package com.example.lend_it.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
/**
 * Класс Вещь (ДТО) - отвечает за то какие данные показывать пользователю
 *
 * @param id - уникальный идентификатор вещи в БД
 * @param name - имя вещи
 * @param description - описание вещи
 * @param available - доступность вещи
 * @author Lobachev
 * @version 1.0

 */
public class ItemDto {
    private final Long id;
    private final String name;
    private final String description;
    private final Boolean available;
}
