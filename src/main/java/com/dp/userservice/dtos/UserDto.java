package com.dp.userservice.dtos;

import com.dp.userservice.models.Role;
import com.dp.userservice.models.User;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class UserDto {
    private long id;
    private String username;
    private List<String> roles;

    public static UserDto from(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setUsername(user.getName());
        userDto.setRoles(new ArrayList<>());

        for (Role role : user.getRole()) {
            userDto.getRoles().add(role.getName());
        }

        return userDto;
    }
}
