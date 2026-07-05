package com.sms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAOImpl implements StudentDAO {

    Connection con = DBConnection.getConnection();

    @Override
    public void addStudent(Student student) {

        String sql = "INSERT INTO students(name,age,course) VALUES(?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Added Successfully.\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void viewStudents() {

        String sql = "SELECT * FROM students";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("---------------------------------------------");
            System.out.printf("%-5s %-15s %-10s %-15s\n", "ID", "NAME", "AGE", "COURSE");
            System.out.println("---------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-15s %-10d %-15s\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"));
            }

            System.out.println("---------------------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully.");
            } else {
                System.out.println("Student ID Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}