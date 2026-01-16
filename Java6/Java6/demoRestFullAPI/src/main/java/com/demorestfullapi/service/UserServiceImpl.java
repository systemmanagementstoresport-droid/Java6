package com.demorestfullapi.service;

import com.demorestfullapi.entity.User;
import com.demorestfullapi.exception.NotFoundException;
import com.demorestfullapi.model.dto.UserDTO;
import com.demorestfullapi.model.mapper.UserMapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserServiceImpl implements UserService {
    private static List<User> userList = new ArrayList<User>();

    static {
        userList.add(new User(1, "Trần Thị Hà Vi", "havilegendss@gmail.com", "0928669906", "havi.png", "123"));
        userList.add(new User(2, "Trần Hà My", "tranhamy@gmail.com", "0971614615", "tranhamy.png", "123"));
        userList.add(new User(3, "Mai Hồng Vũ", "maihongvu@gmail.com", "0973695088", "maihongvu.png", "123"));
        userList.add(new User(4, "Nguyễn Hải Anh", "nguyenhaianh@gmail.com", "0968986953", "nguyenhaianh.png", "123"));
    }

    @Override
    public List<UserDTO> getListUser() {
        List<UserDTO> result = new ArrayList<UserDTO>();
        for (User user : userList) {
            result.add(UserMapper.toUserDto(user));
        }
        return result;
    }

    @Override
    public UserDTO getUserById(int id) {
        for (User user : userList) {
            if (user.getId() == id) {
                return UserMapper.toUserDto(user);
            }
        }
        throw new NotFoundException("User " + id + " không tồn tại trong hệ thống");
    }

    @Override
    public List<UserDTO> searchUser(String keyword) {
        List<UserDTO> result = new ArrayList<UserDTO>();
        for (User user : userList) {
            if (user.getName().contains(keyword)) {
                result.add(UserMapper.toUserDto(user));
            }
        }
        return result;
    }
}
