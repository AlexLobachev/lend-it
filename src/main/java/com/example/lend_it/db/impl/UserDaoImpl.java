package com.example.lend_it.db.impl;

import com.example.lend_it.builder.UserBuilder;
import com.example.lend_it.db.UserDao;
import com.example.lend_it.dto.UserDtoUpdate;
import com.example.lend_it.user.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Component;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Component
@Slf4j
/**
 * Класс маппинга данных из БД
 *
 * @version 1.0
 * @author Lobachev
 */
public class UserDaoImpl implements UserDao {
    private final JdbcTemplate jdbcTemplate;
    private String sqlQuery;

    public UserDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * addUser - добавить пользователя
     */

    @Override
    public User addUser(User user) {
        sqlQuery = "INSERT INTO users (name, email) VALUES (?, ?)";
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(
                connection -> {
                    PreparedStatement ps = connection.prepareStatement(sqlQuery, new String[]{"id"});
                    ps.setString(1, user.getName());
                    ps.setString(2, user.getEmail());
                    return ps;
                },
                keyHolder
        );


        Long id = keyHolder.getKey().longValue();


        return getUser(id);
    }

    /**
     * getUser - получить пользователя
     */
    @Override
    public User getUser(Long idUser) {
        sqlQuery = ("SELECT * " +
                "FROM users " +
                "WHERE id = ?");
        return jdbcTemplate.queryForObject(sqlQuery, this::userMapper, idUser);
    }

    /**
     * getAllUsers - получить всех пользователей
     */
    @Override
    public List<User> getAllUsers() {
        sqlQuery = ("SELECT * " +
                "FROM users");
        return jdbcTemplate.query(sqlQuery, this::userMapper);
    }

    /**
     * updateUser - обновить данные пользователя
     */
    @Override
    public UserDtoUpdate updateUser(UserDtoUpdate user) {
        sqlQuery = ("UPDATE users " +
                "SET  name = ?, email = ? " +
                "WHERE id = ?");
        jdbcTemplate.update(sqlQuery, user.getName(), user.getEmail(), user.getId());
        return user;
    }

    /**
     * deleteUser - удалить пользователя
     */
    @Override
    public void deleteUser(Long idUser) {
        sqlQuery = ("DELETE FROM users WHERE id = ?");
        jdbcTemplate.update(sqlQuery, idUser);
    }

    private User userMapper(ResultSet resultSet, int rowNum) throws SQLException {
        return UserBuilder.userBuilderMapper(resultSet);
    }
}
