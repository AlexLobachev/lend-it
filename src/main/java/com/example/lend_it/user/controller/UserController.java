package com.example.lend_it.user.controller;

import com.example.lend_it.builder.UserBuilder;
import com.example.lend_it.dto.UserDtoUpdate;
import com.example.lend_it.exception.ConflictException;
import com.example.lend_it.exception.NoContent;
import com.example.lend_it.exception.NotFound;
import com.example.lend_it.user.memory.UserStorage;
import com.example.lend_it.user.model.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
@CrossOrigin(origins = "*")
/**
 * Класс контроллер
 * @param userStorage - бин класса для работы с хранилищем пользователей
 * @author Lobachev
 * @version 1.0
 */

public class UserController {

    private final UserStorage userStorage;

    @Autowired
    public UserController(UserStorage userStorage) {
        this.userStorage = userStorage;
    }

    /**
     * addUser - добавить пользователя
     */
    @PostMapping
    public User addUser(@Valid @RequestBody User user) {
        if (userStorage.getAllUsers().stream().anyMatch(x -> x.getEmail().equals(user.getEmail())))
            throw new ConflictException("Email уже существует");
        return userStorage.addUser(user);


    }

    /**
     * getUser - получить пользователя
     */
    @GetMapping("/{userId}")
    public User getUser(@PathVariable("userId") @Min(value = 1, message = "Минимальное значение 1") Long idUser) {
        try {
            return userStorage.getUser(idUser);
        } catch (RuntimeException e) {
            throw new NotFound("Пользователь c ID = " + idUser + " не зарегистрирован");
        }


    }

    /**
     * getAllUsers - получить всех пользователей
     */
    @GetMapping
    public List<User> getAllUsers() {
        try {
            return userStorage.getAllUsers();
        } catch (NoContent e) {
            throw new NoContent("Ни один пользователь не зарегистрирован");
        }
    }

    /**
     * updateUser - обновить данные пользователя
     */
    @PatchMapping("/{userId}")
    public UserDtoUpdate updateUser(@PathVariable("userId") @Min(value = 1, message = "Минимальное значение 1") Long idUser,
                                    @Valid @RequestBody UserDtoUpdate user) {
        User oldUser = getUser(idUser);
        user = UserBuilder.userBuilder(user, oldUser);

        return userStorage.updateUser(user);
    }

    /**
     * deleteUser - удалить пользователя
     */
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable("userId") @Min(value = 1, message = "Минимальное значение 1") Long idUser) {
        userStorage.deleteUser(idUser);
    }


}
