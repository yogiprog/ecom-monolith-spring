package com.example.ecommerce.service.interfaces;

import com.example.ecommerce.model.User;
import com.example.ecommerce.model.dto.UserCreateRequest;
import com.example.ecommerce.model.dto.UserResponse;
import com.example.ecommerce.model.enums.Role;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserResponse createUser(UserCreateRequest user);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    Optional<UserResponse> getUserById(Long id);
    List<User> getAllUsers();
    Optional<User> getUserByEmail(String email);
    Optional<User> getUserByUsername(String username);
    List<User> getUsersByRole(Role role);
}
