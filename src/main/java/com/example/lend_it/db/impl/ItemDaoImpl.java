package com.example.lend_it.db.impl;

import com.example.lend_it.builder.ItemBuilder;
import com.example.lend_it.db.ItemDao;
import com.example.lend_it.dto.ItemDtoUpdate;
import com.example.lend_it.item.model.Item;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Component
@Slf4j
/**
 * Класс - для получения вещей из БД
 * @author Lobachev
 * @version 1.0
 */
public class ItemDaoImpl implements ItemDao {

    private final JdbcTemplate jdbcTemplate;
    private String sqlQuery;

    public ItemDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * addItem - добавить вещь
     */

    @Override
    public Item addItem(Item item) {
        sqlQuery = ("INSERT INTO items (name, description,available,user_id) VALUES (?,?,?,?)");

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(
                con -> {
                    PreparedStatement ps = con.prepareStatement(sqlQuery, new String[]{"id"});
                    ps.setString(1, item.getName());
                    ps.setString(2, item.getDescription());
                    ps.setBoolean(3, item.getAvailable());
                    ps.setLong(4, item.getIdUser());
                    return ps;
                },
                keyHolder
        );
        Long id = keyHolder.getKey().longValue();

        return getItem(id);
    }

    /**
     * getItem - получить вещь
     */
    @Override
    public Item getItem(@PathVariable("itemId") Long idItem) {
        sqlQuery = ("SELECT * " +
                "FROM items " +
                "WHERE id = ?");
        return jdbcTemplate.queryForObject(sqlQuery, this::itemMapper, idItem);
    }

    /**
     * getAllItems - получить все вещи
     */

    @Override
    public List<Item> getAllItems() {
        sqlQuery = ("SELECT * " +
                "FROM items " +
                "WHERE available = ?");
        return jdbcTemplate.query(sqlQuery, this::itemMapper, true);
    }

    /**
     * getAllByUserId - получить вещи пользователя по его идентификатору
     */
    @Override
    public List<Item> getAllItemByUserId(Long idUser) {
        sqlQuery = ("SELECT * " +
                "FROM items " +
                "WHERE user_id = ? AND available = ?");
        return jdbcTemplate.query(sqlQuery, this::itemMapper, idUser, true);
    }

    /**
     * updateItem - обновить вещь
     */

    @Override
    public ItemDtoUpdate updateItem(ItemDtoUpdate item) {

        sqlQuery = ("UPDATE items SET name = ?, description = ?, available = ? " +
                "WHERE user_id = ?");
        jdbcTemplate.update(sqlQuery, item.getName(), item.getDescription(), item.getAvailable(), item.getIdUser());
        return item;
    }

    /**
     * deleteItem - удалить вещь
     */
    @Override
    public void deleteItem(@PathVariable("itemId") Long idItem) {
        sqlQuery = ("DELETE " +
                "FROM items " +
                "WHERE id = ?");
        jdbcTemplate.update(sqlQuery, idItem);
    }

    /**
     * searchItemByDescriptionAndName - поиск вещи по имени или описанию
     */
    @Override
    public List<Item> searchItemByDescriptionAndName(String text) {
        String sqlQuery = ("SELECT * " +
                "FROM items " +
                "WHERE (name ILIKE ? OR description ILIKE ?) AND available = ?");

        // Формируем шаблон поиска с % для поиска подстроки
        String searchPattern = "%" + text + "%";
        return jdbcTemplate.query(sqlQuery, this::itemMapper, searchPattern, searchPattern, true);
    }


    private Item itemMapper(ResultSet resultSet, int rowNum) throws SQLException {
        return ItemBuilder.itemBuildMapper(resultSet);
    }
}
