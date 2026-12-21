package com.booking.users;

import java.sql.SQLException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean addUser(User user) throws SQLException {
        UserValidator.validateName(user.getName());
        UserValidator.validateEmail(user.getEmail());
        return userRepository.addUser(
            user.getName(),
            user.getEmail()
        );
    }

    public User getUserById(long id) throws SQLException {
        User user = userRepository.getUserById(id);
        if(user == null) {
            throw new IllegalArgumentException("Неверный id пользователя");
        }
        return user;
    }

    public List<User> getAllUsers() throws SQLException {
        List<User> list = userRepository.getAllUsers();
        return list;
    }

    public User getUserByEmail(String email) throws SQLException {
        User user = userRepository.getUserByEmail(email);
        if(user == null) {
            throw new IllegalArgumentException("Неверный введеный email пользователя");
        }
        return user;
    }

    public boolean updateUser(long id, String name, String email) throws SQLException {
        UserValidator.validateName(name);
        UserValidator.validateEmail(email);
        return userRepository.updateUser(id, name, email);
    }

    public boolean deleteUser(long id) throws SQLException {
        return userRepository.deleteUser(id);
    }
}
