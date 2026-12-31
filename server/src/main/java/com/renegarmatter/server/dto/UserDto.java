package com.renegarmatter.server.dto;

import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.security.Permission;
import java.util.List;
import java.util.Set;

@Getter
@AllArgsConstructor
public class UserDto {
    private String userCode;
    private String username;
    private Set<Role> roles;
    private Boolean active;
    private Set<Permission> permissions;

    public UserDto(User user){

        username = user.getUsername();
        active = user.isActive();
        userCode = user.getUserCode();
        roles = user.getRoles();

    }

    public static List<UserDto> listToDto(List<User> usersList){
        return usersList.stream().map(UserDto::new).toList();
    }
}
