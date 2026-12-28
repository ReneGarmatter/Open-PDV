package com.renegarmatter.server.dto;

import com.renegarmatter.server.model.Permission;
import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Getter
@AllArgsConstructor
public class UserDto {
    private String userCode;
    private String username;
    private Role userRole;
    private Boolean active;
    private Set<Permission> permissions;

    public UserDto(User user){

        username = user.getUsername();
        userRole = user.getRole();
        active = user.isActive();
        userCode = user.getUserCode();
        permissions = user.getPermissions();

    }

    public static List<UserDto> listToDto(List<User> usersList){
        return usersList.stream().map(UserDto::new).toList();
    }
}
