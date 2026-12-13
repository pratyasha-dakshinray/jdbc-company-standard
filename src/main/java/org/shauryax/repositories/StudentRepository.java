package org.shauryax.repositories;

import org.shauryax.config.DBConnections;
import org.shauryax.dto.StudentDto;
import org.shauryax.entity.StudentEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
        String query = "select * from student where id = ?";
        int id = 8;

        try {
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int studentId = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println("studentId: " + studentId);
                System.out.println("name: " + name);
                System.out.println("age: " + age);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return studentEntity;
    }

    public void deleteStudentInfoById(int id) {
        Connection conn = DBConnections.getConnection();
        PreparedStatement pstmt = null;
        String query = "DELETE FROM student WHERE id = ?";
        try {
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " rows deleted");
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

    public void updateStudentInfo(StudentEntity studentEntity) {
        Connection conn = DBConnections.getConnection();
        PreparedStatement pstmt = null;
        String query = "UPDATE student SET name = ?, age = ? WHERE id = ?";
        try {
            pstmt = conn.prepareStatement(query);
            pstmt.setNString(1,studentEntity.getName());
            pstmt.setInt(2,studentEntity.getAge());
            pstmt.setInt(3,studentEntity.getId());
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " rows updated");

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

    public StudentEntity[] getAllStudentInfo() {
        StudentEntity[] studentEntitys = new StudentEntity[10];
        Connection conn = DBConnections.getConnection();
        PreparedStatement pstmt = null;
        String query = "select * from student";

        try {
            pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            int i = 0;
            while (rs.next()) {
                StudentEntity studentEntity = new StudentEntity();
                studentEntity.setId(rs.getInt("id"));
                studentEntity.setName(rs.getString("name"));
                studentEntity.setAge(rs.getInt("age"));
                if(i <8){
                    studentEntitys[i] = studentEntity;
                    i++;
                }
            }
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

        return studentEntitys;
    }
}
