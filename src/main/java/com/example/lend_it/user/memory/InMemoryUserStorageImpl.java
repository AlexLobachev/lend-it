package com.example.lend_it.user.memory;

import com.example.lend_it.db.UserDao;
import com.example.lend_it.dto.UserDtoUpdate;
import com.example.lend_it.user.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Класс - для хранения пользователей
 *
 * @author Lobachev
 * @version 1.0
 */
@Component
public class InMemoryUserStorageImpl implements UserStorage {
    private final UserDao userDao;

    @Autowired
    public InMemoryUserStorageImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    /**
     * addUser - добавить пользователя
     */
    @Override
    public User addUser(User user) {
        return userDao.addUser(user);
    }

    /**
     * getUser - получить пользователя
     */
    @Override
    public User getUser(Long idUser) {

        return userDao.getUser(idUser);
    }

    /**
     * getAllUsers - получить всех пользователей
     */
    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    /**
     * updateUser - обновить данные пользователя
     */
    @Override
    public UserDtoUpdate updateUser(UserDtoUpdate user) {
        return userDao.updateUser(user);
    }

    /**
     * deleteUser - удалить пользователя
     */
    @Override
    public void deleteUser(Long idUser) {
        userDao.deleteUser(idUser);
    }
}
