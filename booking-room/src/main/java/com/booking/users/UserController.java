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

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponce> getAllUsers() throws SQLException {
        return userService.getAllUsers()
            .stream()
            .map(UserMapper::toResponse)
            .toList();
    }

    @GetMapping("/{email}")
    public UserResponce getUserByEmail(@PathVariable String email) throws SQLException {
        User user = userService.getUserByEmail(email);
        return UserMapper.toResponse(user);
    }

    @GetMapping("/{id}")
    public UserResponce getUserById(@PathVariable long id) throws SQLException {
        User user = userService.getUserById(id);
        return UserMapper.toResponse(user);
    }


    @PostMapping
    public boolean addUser(@RequestBody UserRequest request) throws SQLException {
        User user = UserMapper.toEntity(request);
        return userService.addUser(user);
    }

    @PutMapping("/{id}")
    public boolean updateUser(@PathVariable long id, @RequestBody UserRequest userRequest) throws SQLException {
        User user = UserMapper.toEntity(userRequest);
        return userService.updateUser(id, user.getName(), user.getEmail());
    }

    @DeleteMapping("/{id}")
    public boolean deleteUser(@PathVariable long id) throws SQLException {
        return userService.deleteUser(id);
    }
}
