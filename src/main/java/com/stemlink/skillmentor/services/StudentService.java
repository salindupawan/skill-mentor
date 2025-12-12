package com.stemlink.skillmentor.services;

import com.stemlink.skillmentor.dtos.student.StudentCreateRequestDTO;
import com.stemlink.skillmentor.entities.Student;
import org.springframework.stereotype.Service;

@Service
public interface StudentService {
    Student addStudent(StudentCreateRequestDTO studentDTO);
}
