package com.example.javaspringjpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "students")  // DB-da table adini deyismek ucun
@Data // Getter setter evezi
@NoArgsConstructor // bos constructor yaradir
@AllArgsConstructor // dolu constructor yaradir
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment
    private int id;

    @Column(name = "student_name", nullable = false) // null ola bilmez
    private String name;

    @Column(name = "student_surname", nullable = false)
    private String surname;

    @Column(name = "student_age", nullable = false)
    private int age;

    @Column(name = "student_number",nullable = false, unique = true) // hamida telebe nomre ferqli olur
    private String studentNumber;
}
