package com.example.springdemo.students.controller;

import com.example.springdemo.students.dto.StudentDto;
import com.example.springdemo.students.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/v1/students")
@RequiredArgsConstructor
public class StudentController {
    public final StudentService studentService;

    @GetMapping
    public List<StudentDto> getAllStudents() {
        return studentService.getAllStudents();
    }
    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }
    @PostMapping
    @ResponseStatus(CREATED)
    public void addStudent(@RequestBody StudentDto studentDto) {
        studentService.addStudent(studentDto);
    }
    @PutMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void updateStudent(@PathVariable Integer id, @RequestBody StudentDto studentDto) {
        studentService.updateStudent(id,studentDto);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteStudent(@PathVariable Integer id) {
         studentService.deleteStudent(id);
    }
}


