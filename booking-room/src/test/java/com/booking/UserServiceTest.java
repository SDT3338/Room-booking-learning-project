package com.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.sql.SQLException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.booking.users.UserRepository;
import com.booking.users.UserService;
import com.booking.users.User;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import java.util.List;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserService userService;

    @Test
    public void testGetUserById() throws SQLException {
        User user = new User(1, "Dmitry", "test@gmail.com");
        when(userRepository.getUserById(1)).thenReturn(user);
        User result = userService.getUserById(1);
        assertEquals(user, result);
        verify(userRepository).getUserById(1);
    }
    

    @Test
    public void testGetUserByNotFoundId() throws SQLException {
        when(userRepository.getUserById(1)).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> userService.getUserById(1));
        verify(userRepository).getUserById(1);
    }

    @Test
    public void testGetUserByEmail() throws SQLException {
        User user = new User("Dmitry", "test@test.com");
        when(userRepository.getUserByEmail("test@test.com")).thenReturn(user);
        User result = userService.getUserByEmail("test@test.com");
        assertEquals(user, result);
        verify(userRepository).getUserByEmail("test@test.com");
    }

    @Test
    public void testGetUserByInvalidEmail() throws SQLException {
        when(userRepository.getUserByEmail("invalidemail")).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> userService.getUserByEmail("invalidemail"));
        verify(userRepository).getUserByEmail("invalidemail");
    }

    @Test
    public void testGetAllUsers() throws SQLException {
        User user1 = new User("Dmitry", "test@test.com");
        User user2 = new User("Almaz", "test1@test.com");
        List<User> users = List.of(user1, user2);
        when(userRepository.getAllUsers()).thenReturn(users);
        List<User> result = userService.getAllUsers();
        assertEquals(users, result);
        verify(userRepository).getAllUsers();
    }

    @Test
    public void testAddUser() throws SQLException {
        User user1 = new User("Dmitry", "test@test.com");
        when(userRepository.addUser("Dmitry", "test@test.com")).thenReturn(true);
        assertTrue(userService.addUser(user1));
        verify(userRepository).addUser("Dmitry", "test@test.com");
    }

    @Test
    public void testAddIncorrectUser() throws SQLException {
        User user1 = new User("Dmitry", "nehochu");
        assertThrows(IllegalArgumentException.class, () -> userService.addUser(user1));
        verify(userRepository, never()).addUser("Dmitry", "nehochu");
    }

    @Test
    public void testUpdateUser() throws SQLException {
        when(userRepository.updateUser(1, "Dmitry", "test@test.com")).thenReturn(true);
        assertTrue(userService.updateUser(1, "Dmitry", "test@test.com"));
        verify(userRepository).updateUser(1, "Dmitry", "test@test.com");
    }

    @Test
    public void testUpdateUserWithIncorrect() throws SQLException {
        assertThrows(IllegalArgumentException.class, () -> userService.updateUser(1, "Dmitry", "net"));
        verify(userRepository, never()).updateUser(1, "Dmitry", "net");
    }

    @Test
    public void testDeleteUser() throws SQLException {
        when(userRepository.deleteUser(1)).thenReturn(true);
        assertTrue(userService.deleteUser(1));
        verify(userRepository).deleteUser(1);
    }

    @Test
    public void testDeleteNotFoundUser() throws SQLException {
        when(userRepository.deleteUser(10000)).thenReturn(false);
        assertFalse(userService.deleteUser(10000));
        verify(userRepository).deleteUser(10000);
    }
}
