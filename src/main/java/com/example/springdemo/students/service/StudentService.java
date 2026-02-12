package com.example.springdemo.students.service;

import com.example.springdemo.students.dto.StudentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class StudentService {
    public List<StudentDto> studentList = new ArrayList<>();

    public List<StudentDto> getAllStudents() {
        StudentDto studentDto = new StudentDto("Aytac", 21L, 345, "aytachuseynzade@gmail.com");
        StudentDto studentDto1 = new StudentDto("Elvis", 21L, 123, "elviraqafarova@gmail.com");
        studentList.add(studentDto);
        studentList.add(studentDto1);
        return studentList;
    }
    public StudentDto getStudentById(Integer id) {
        return studentList.get(id);
    }
    public void addStudent(StudentDto studentDto) {
        studentList.add(studentDto);
    }
    public void updateStudent(Integer id, StudentDto studentDto) {
        var student = studentList.get(id);
        student.setName(studentDto.getName());
        student.setAge(studentDto.getAge());
    }
    public void deleteStudent(Integer id) {
        studentList.remove(id);
    }
}
