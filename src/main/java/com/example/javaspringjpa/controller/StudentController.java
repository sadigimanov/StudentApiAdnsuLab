package com.example.javaspringjpa.controller;

import com.example.javaspringjpa.entity.Student;
import com.example.javaspringjpa.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")  // butun url'lerin evveline bunu yazacaq
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentsByID(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    @PostMapping("/new")
    public Student addStudent(@RequestBody Student student) { // RequestBody frontend-dən (Postman, React) gələn JSON datasını Java obyektinə çevirmək üçündür.
        return studentService.addStudent(student);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable int id) {// PathVariable id'ni url vasitesiyle gondereceyimizi bilsin deye
        studentService.deleteStudent(id);
    }

    @PutMapping("/edit/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }
}

