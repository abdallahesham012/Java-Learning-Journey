package com.abdallah;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentQuery {
	
	public void insertStudent(Student student) throws Exception {
        Connection con = DatabaseConnection.getConnection();

        String sql = "INSERT INTO Students(name, email, phone) VALUES(?, ?, ?)";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, student.getName());
        stmt.setString(2, student.getEmail());
        stmt.setString(3, student.getPhone());

        stmt.executeUpdate();
        con.close();
    }
	
	public List<Student> readStudents() throws Exception {
        Connection con = DatabaseConnection.getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Students");

        List<Student> students = new ArrayList<>();
        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setPhone(rs.getString("phone"));
            students.add(s);
        }

        con.close();
        return students;
    }
	
	public void updateStudent(Student s) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "UPDATE Students SET name=?, email=?, phone=? WHERE id=?";
        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, s.getName());
        stmt.setString(2, s.getEmail());
        stmt.setString(3, s.getPhone());
        stmt.setInt(4, s.getId());

        stmt.executeUpdate();
        con.close();
    }
	
	public void deleteStudent(int id) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        String sql = "DELETE FROM Students WHERE id=?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);

        stmt.executeUpdate();
        con.close();
    }
	
}
