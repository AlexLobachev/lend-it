package com.example.lend_it.item.memory;

import com.example.lend_it.dto.ItemDtoUpdate;
import com.example.lend_it.item.model.Item;

import java.util.List;

public interface ItemStorage {
    Item addItem(Item item);

    Item getItem(Long idItem);

    List<Item> getAllItems();

    List<Item> getAllItemByUserId(Long idUser);

    ItemDtoUpdate updateItem(ItemDtoUpdate item);

    void deleteItem(Long idItem);
}
