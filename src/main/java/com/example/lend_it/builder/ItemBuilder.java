package com.example.lend_it.builder;

import com.example.lend_it.dto.ItemDtoUpdate;
import com.example.lend_it.item.model.Item;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Класс конструктор - для обновления вещи
 * @author Lobachev
 * @version 1.0
 */
public class ItemBuilder {
    public static Item itemBuild(Long idItem,Long idUser ,Item item) {

        return Item.builder()
                .id(idItem)
                .name(item.getName())
                .description(item.getDescription())
                .available(item.getAvailable())
                .idUser(idUser)
                .build();
    }
    public static ItemDtoUpdate itemBuild(Item oldItem, ItemDtoUpdate item) {
        return ItemDtoUpdate.builder()
                .id(oldItem.getId())
                .name(item.getName() != null ? item.getName() : oldItem.getName())
                .description(item.getDescription() != null ? item.getDescription() : oldItem.getDescription())
                .available(item.getAvailable() != null ? item.getAvailable() : oldItem.getAvailable())
                .idUser(oldItem.getIdUser())
                .build();
    }
    public static Item itemBuildMapper(ResultSet resultSet)throws SQLException {
        return Item.builder()
                .id(resultSet.getLong("id"))
                .name(resultSet.getString("name"))
                .description(resultSet.getString("description"))
                .available(resultSet.getBoolean("available"))
                .idUser(resultSet.getLong("user_id"))
                .build();
    }
}
