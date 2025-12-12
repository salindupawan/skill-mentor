package com.stemlink.skillmentor.services.impl;

import com.stemlink.skillmentor.dtos.user.UserCreateRequestDTO;
import com.stemlink.skillmentor.entities.User;
import com.stemlink.skillmentor.repositories.UserRepository;
import com.stemlink.skillmentor.services.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
@Data
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public User addUser(UserCreateRequestDTO userDTO) {
        try {
            User user = modelMapper.map(userDTO, User.class);
            return userRepository.save(user);
        }catch (Exception e){
            throw new RuntimeException("Error while creating user :" +e.getMessage(),e);
        }
    }
}


