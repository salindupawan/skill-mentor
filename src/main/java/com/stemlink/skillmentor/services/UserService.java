package com.stemlink.skillmentor.services;

import com.stemlink.skillmentor.dtos.user.UserCreateRequestDTO;
import com.stemlink.skillmentor.entities.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    User addUser(UserCreateRequestDTO userDTO);
}
