package com.demorestfullapi.model.mapper;

import com.demorestfullapi.entity.User;
import com.demorestfullapi.model.dto.UserDTO;

public class UserMapper {
    public static UserDTO toUserDto(User user) {
        UserDTO tmp = new UserDTO();
        tmp.setId(user.getId());
        tmp.setName(user.getName());
        tmp.setEmail(user.getEmail());
        tmp.setPhone(user.getPhone());
        tmp.setAvatar(user.getAvatar());
        return tmp;
    }
}
