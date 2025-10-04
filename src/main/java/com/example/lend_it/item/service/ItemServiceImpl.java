package com.example.lend_it.item.service;

import com.example.lend_it.db.ItemDao;
import com.example.lend_it.item.model.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
/**
 * Класс - для хранения вещей пользователей
 *
 * @version 1.0
 * @author Lobachev
 */

public class ItemServiceImpl implements ItemService {
    private final ItemDao itemDao;

    @Autowired
    public ItemServiceImpl(ItemDao itemDao) {
        this.itemDao = itemDao;
    }

    /**
     * searchItemByDescriptionAndName - поиск вещи по имени или описанию
     */
    @Override
    public List<Item> searchItemByDescriptionAndName(String text) {
        return itemDao.searchItemByDescriptionAndName(text);
    }
}
