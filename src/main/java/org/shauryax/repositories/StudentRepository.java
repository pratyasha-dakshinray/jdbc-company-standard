package org.shauryax.repositories;

import org.shauryax.config.DBConnections;
import org.shauryax.dto.StudentDto;
import org.shauryax.entity.StudentEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRepository {

    private DBConnections dbConnections = new DBConnections();

    public static void createStudent(StudentEntity studentEntity) {

        Connection conn = DBConnections.getConnection();
        PreparedStatement pstmt = null;
        String query = "insert into student values(?,?,?)";
        try {
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1,studentEntity.getId());
            pstmt.setString(2,studentEntity.getName());
            pstmt.setInt(3,studentEntity.getAge());
            int rows = pstmt.executeUpdate();

            System.out.println( rows + " row updated");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

  

    public StudentEntity getStudentById(Integer StudentId) {
        StudentEntity studentEntity = new StudentEntity();
        Connection conn = DBConnections.getConnection();
        PreparedStatement pstmt = null;
        String query = "select * from student where stud_id = ?";

        try {
            pstmt = conn.prepareStatement(query);
            int id;
            pstmt.setInt(1,id);
            ResultSet rs = pstmt.executeQuery();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }




    }
}
