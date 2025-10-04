package com.example.lend_it.item.controller;

import com.example.lend_it.builder.ItemBuilder;
import com.example.lend_it.dto.ItemDtoUpdate;
import com.example.lend_it.exception.NoContent;
import com.example.lend_it.exception.NotFound;
import com.example.lend_it.item.memory.ItemStorage;
import com.example.lend_it.item.model.Item;
import com.example.lend_it.item.service.ItemService;
import com.example.lend_it.user.memory.UserStorage;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@Slf4j
@CrossOrigin(origins = "*")
/**
 * Класс контроллер - для хранения вещей пользователей
 * @author Lobachev
 * @version 1.0
 */
public class ItemController {
    private final ItemStorage itemStorage;
    private final UserStorage userStorage;
    private final ItemService itemService;


    public ItemController(ItemStorage itemStorage, UserStorage userStorage, ItemService itemService) {
        this.itemStorage = itemStorage;
        this.userStorage = userStorage;
        this.itemService = itemService;
    }

    /**
     * addItem - добавить вещь
     */
    @PostMapping
    public Item addItem(@RequestHeader("X-Sharer-User-Id")
                        @Min(value = 1, message = "Минимальное значение 1") Long idUser,
                        @Valid @RequestBody Item item) {
        try {
            userStorage.getUser(idUser);
        } catch (RuntimeException e) {
            throw new NotFound("Пользователь c ID = " + idUser + " не зарегистрирован");
        }
        item = ItemBuilder.itemBuild(null, idUser, item);
        return itemStorage.addItem(item);
    }

    /**
     * getItem - получить вещь
     */
    @GetMapping("/{itemId}")
    public Item getItem(@PathVariable("itemId")
                        @Min(value = 1, message = "Минимальное значение 1") Long idItem) {
        try {
            return itemStorage.getItem(idItem);
        } catch (NotFound e) {
            throw new NotFound("Пользователь с ID = " + idItem + " не найден");
        }

    }

    /**
     * getAllItems - получить все вещи
     */

    /**
     * getAllByUserId - получить вещи пользователя по его идентификатору
     */
    @GetMapping
    public List<Item> getAllItems(@RequestHeader(value = "X-Sharer-User-Id", defaultValue = "All")
                                  @Min(value = 1, message = "Минимальное значение 1") String idUser) {
        if (idUser.equals("All")) {
            try {
                return itemStorage.getAllItems();
            } catch (NoContent e) {
                throw new NoContent("Ни одной вещи не зарегистрировано");
            }
        }

        return itemStorage.getAllItemByUserId(Long.parseLong(idUser));
    }

    /**
     * updateItem - обновить вещь
     */

    @PatchMapping("/{itemId}")
    public ItemDtoUpdate updateItem(@RequestHeader("X-Sharer-User-Id") @Min(value = 1, message = "Минимальное значение 1") Long idUser,
                                    @PathVariable("itemId") @Min(value = 1, message = "Минимальное значение 1") Long idItem,
                                    @Valid @RequestBody ItemDtoUpdate item) {
        userStorage.getUser(idUser);
        Item oldItem = itemStorage.getItem(idItem);
        if (!oldItem.getIdUser().equals(idUser))
            throw new NotFound("Вы не являетесь владельцем этой вещи");
        log.debug("ITEM >>>>>   " + oldItem);
        item = ItemBuilder.itemBuild(oldItem, item);

        return itemStorage.updateItem(item);
    }

    /**
     * deleteItem - удалить вещь
     */
    @DeleteMapping("/{itemId}")
    public void deleteItem(@PathVariable("itemId") @Min(value = 1, message = "Минимальное значение 1") Long idItem) {
        itemStorage.deleteItem(idItem);
    }

    /**
     * searchItemByDescriptionAndName - поиск вещи по имени или описанию
     */
    @GetMapping("/search")
    public List<Item> searchItemByDescriptionAndName(@RequestParam(defaultValue = "Не искать ничего !") String text) {

        return itemService.searchItemByDescriptionAndName(text);
    }

}
