package com.luv2code.cruddemo.dao;

import com.luv2code.cruddemo.entity.Student;

import java.util.List;

public interface StudentDao {
    // create student
    void save(Student student);

    //read student information
    Student findById(Integer id);

    //list all students
    List<Student> findAll();

    //List students by last name
    List<Student> findByLastName(String lastName);

    //update student
    void update(Student student);

    //delete a student
    void delete(Integer id);

    //delete all students
    int deleteAll();
}
