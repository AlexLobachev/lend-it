package com.example.lend_it.db;

import com.example.lend_it.dto.ItemDtoUpdate;
import com.example.lend_it.item.model.Item;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface ItemDao {
    Item addItem(Item item);

    Item getItem(@PathVariable("itemId") Long idItem);

    List<Item> getAllItems();

    List<Item> getAllItemByUserId(Long idUser);

    ItemDtoUpdate updateItem(ItemDtoUpdate item);

    void deleteItem(@PathVariable("itemId") Long idItem);

    List<Item> searchItemByDescriptionAndName(String search);
}
