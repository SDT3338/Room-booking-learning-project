package com.booking.users;

import java.sql.SQLException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
    name = "Users",
    description = "Управление пользователями"
)
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
        summary = "Получить всех пользователей",
        description = "Возвращает список всех пользователей"
    )
    @GetMapping
    public List<UserResponce> getAllUsers() throws SQLException {
        return userService.getAllUsers()
            .stream()
            .map(UserMapper::toResponse)
            .toList();
    }

    @Operation(
        summary = "Получить пользователя по email",
        description = "Возвращает информацию о пользователе по email"
    )
    @GetMapping("/email/{email}")
    public UserResponce getUserByEmail(@PathVariable String email) throws SQLException {
        User user = userService.getUserByEmail(email);
        return UserMapper.toResponse(user);
    }

    @Operation(
        summary = "Получить пользователя по id",
        description = "Возвращает информацию о пользователе по его id"
    )
    @GetMapping("/id/{id}")
    public UserResponce getUserById(@PathVariable long id) throws SQLException {
        User user = userService.getUserById(id);
        return UserMapper.toResponse(user);
    }

    @Operation(
        summary = "Добавить нового пользователя",
        description = "Добавляет нового пользователя"
    )
    @PostMapping
    public boolean addUser(@RequestBody UserRequest request) throws SQLException {
        User user = UserMapper.toEntity(request);
        return userService.addUser(user);
    }

    @Operation(
        summary = "Обновить информацию о пользователе через его id",
        description = "Обновляет информацию о пользователе по его id"
    )
    @PutMapping("/{id}")
    public boolean updateUser(@PathVariable long id, @RequestBody UserRequest userRequest) throws SQLException {
        User user = UserMapper.toEntity(userRequest);
        return userService.updateUser(id, user.getName(), user.getEmail());
    }

    @Operation(
        summary = "Удалить пользователя по его id",
        description = "Удаляет пользователя по его id"
    )
    @DeleteMapping("/{id}")
    public boolean deleteUser(@PathVariable long id) throws SQLException {
        return userService.deleteUser(id);
    }
}
