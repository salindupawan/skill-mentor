package com.stemlink.skillmentor.services.impl;

import com.stemlink.skillmentor.dtos.student.StudentCreateRequestDTO;
import com.stemlink.skillmentor.dtos.user.UserCreateRequestDTO;
import com.stemlink.skillmentor.entities.Student;
import com.stemlink.skillmentor.entities.User;
import com.stemlink.skillmentor.entities.UserType;
import com.stemlink.skillmentor.repositories.StudentRepository;
import com.stemlink.skillmentor.services.StudentService;
import com.stemlink.skillmentor.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;


    @Override
    public Student addStudent(StudentCreateRequestDTO studentDTO) {
        try {
            UserCreateRequestDTO userDTO = modelMapper.map(studentDTO, UserCreateRequestDTO.class);
            userDTO.setUserType(UserType.STUDENT);

            User user = userService.addUser(userDTO);

            Student student = modelMapper.map(studentDTO, Student.class);
            student.setUser(user);
            return studentRepository.save(student);
        }catch (Exception e){
            throw new RuntimeException("Error while creating user :" +e.getMessage(),e);
        }
    }
}
