package com.example.lend_it.user.memory;


import com.example.lend_it.dto.UserDtoUpdate;
import com.example.lend_it.user.model.User;

import java.util.List;

public interface UserStorage {
    User addUser(User user);

    User getUser(Long idUser);

    List<User> getAllUsers();

    UserDtoUpdate updateUser(UserDtoUpdate user);

    void deleteUser(Long idUser);

}
