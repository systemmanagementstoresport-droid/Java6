package com.demorestfullapi.service;

import com.demorestfullapi.entity.User;
import com.demorestfullapi.model.dto.UserDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    public List<UserDTO> getListUser();

    public UserDTO getUserById(int id);

    public List<UserDTO> searchUser(String keyword);
}
