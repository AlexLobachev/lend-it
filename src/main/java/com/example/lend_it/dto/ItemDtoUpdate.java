package com.example.lend_it.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ItemDtoUpdate {
    private final Long id;
    private final String name;
    private final String description;
    private final Boolean available;
    private final Long idUser;
}
