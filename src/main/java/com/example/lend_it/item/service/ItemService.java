package com.example.lend_it.item.service;

import com.example.lend_it.item.model.Item;

import java.util.List;

public interface ItemService {
    List<Item> searchItemByDescriptionAndName(String text);
}
