package com.example.javaspringjpa.service;

import com.example.javaspringjpa.entity.Student;
import com.example.javaspringjpa.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll(); // DB'daki butun userleri getirecek
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    public Student updateStudent(int id, Student student) {
        Optional<Student> foundedStudent = studentRepository.findById(id);

        if(foundedStudent.isPresent()){

            Student newStudent = foundedStudent.get();

            newStudent.setName(student.getName());
            newStudent.setSurname(student.getSurname());
            newStudent.setAge(student.getAge());
            newStudent.setStudentNumber(student.getStudentNumber());

            return studentRepository.save(newStudent);
        }
        return null;
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id).get();
    }
}
