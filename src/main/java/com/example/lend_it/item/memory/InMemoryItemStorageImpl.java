package com.example.lend_it.item.memory;

import com.example.lend_it.db.ItemDao;
import com.example.lend_it.dto.ItemDtoUpdate;
import com.example.lend_it.item.model.Item;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
/**
 * Класс - для хранения вещей пользователей
 * @author Lobachev
 * @version 1.0
 */
public class InMemoryItemStorageImpl implements ItemStorage {
    private final ItemDao itemDao;

    public InMemoryItemStorageImpl(ItemDao itemDao) {
        this.itemDao = itemDao;
    }

    /**
     * addItem - добавить вещь
     */
    @Override
    public Item addItem(Item item) {
        return itemDao.addItem(item);
    }

    /**
     * getItem - получить вещь
     */
    @Override
    public Item getItem(Long idItem) {
        return itemDao.getItem(idItem);
    }

    /**
     * getAllItems - получить все вещи
     */
    @Override
    public List<Item> getAllItems() {
        return itemDao.getAllItems();
    }

    /**
     * getAllByUserId - получить вещи пользователя по его идентификатору
     */
    @Override
    public List<Item> getAllItemByUserId(Long idUser) {
        return itemDao.getAllItemByUserId(idUser);
    }

    /**
     * updateItem - обновить вещь
     */
    @Override
    public ItemDtoUpdate updateItem(ItemDtoUpdate item) {
        return itemDao.updateItem(item);
    }

    /**
     * deleteItem - удалить вещь
     */
    @Override
    public void deleteItem(Long idItem) {
        itemDao.deleteItem(idItem);
    }
}
