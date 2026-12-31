package com.renegarmatter.server.service;

import com.renegarmatter.server.dto.UserDto;
import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.model.User;

import java.util.List;
import java.util.Set;

public interface UserService {

    UserDto create(String username, Set<Role> roles, String password);
    UserDto findById(Long id);
    User findEntityById(Long id);
    List<UserDto> findAll();
    void changePassword(Long id, String currentPassword, String newPassword);
    void delete(Long id);
    boolean adminExists();
    boolean userExists(String username);
}
