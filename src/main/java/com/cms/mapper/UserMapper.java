package com.cms.mapper;

import com.cms.dto.response.TokenDto;
import com.cms.enums.Role;
import com.cms.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static User convertDtoToEntity(String username, String password, Role role){

        User user = new User(); // this user has no id
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        return user;
    }
}
