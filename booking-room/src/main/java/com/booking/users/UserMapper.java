package com.booking.users;

public class UserMapper {
    public static UserResponce toResponse(User user) {
        return new UserResponce(
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }

    public static User toEntity(UserRequest userRequest) {
        return new User(userRequest.name(), userRequest.email());
    }
}
