package com.sms;

public interface StudentDAO {

    void addStudent(Student student);

    void viewStudents();

    void deleteStudent(int id);

}