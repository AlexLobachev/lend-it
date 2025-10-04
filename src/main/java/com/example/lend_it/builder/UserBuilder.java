package com.example.lend_it.builder;

import com.example.lend_it.dto.UserDtoUpdate;
import com.example.lend_it.user.model.User;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Класс конструктор - для обновления пользователя
 *
 * @author Lobachev
 * @version 1.0
 */
public class UserBuilder {
    public static UserDtoUpdate userBuilder(UserDtoUpdate user, User oldUser) {
        return UserDtoUpdate.builder()
                .id(oldUser.getId())
                .name(user.getName()!=null ? user.getName() : oldUser.getName())
                .email(user.getEmail()!=null ? user.getEmail() : oldUser.getEmail())
                .build();
    }

    public static User userBuilderMapper(ResultSet resultSet) throws SQLException {
        return User.builder()
                .id(resultSet.getLong("id"))
                .name(resultSet.getString("name"))
                .email(resultSet.getString("email"))
                .build();
    }


}
