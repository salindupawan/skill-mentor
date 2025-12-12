package com.stemlink.skillmentor.controllers.v1;

import com.stemlink.skillmentor.controllers.AbstractController;
import com.stemlink.skillmentor.dtos.student.StudentCreateRequestDTO;
import com.stemlink.skillmentor.entities.Student;
import com.stemlink.skillmentor.services.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/students")
@Slf4j
@RequiredArgsConstructor
public class StudentController extends AbstractController {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> createStudent(@Validated @RequestBody StudentCreateRequestDTO student) {
        return sendCreatedResponse(studentService.addStudent(student));
    }
}
