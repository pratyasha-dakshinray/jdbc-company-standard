package org.shauryax.controller;

import org.shauryax.dto.StudentDto;
import org.shauryax.service.StudentService;
import org.shauryax.service.serviceimpl.StudentServiceImpl;

public class GetAllStudentController {
    private static StudentService studentService = new StudentServiceImpl();

    public static void main(String[] args) {

        StudentDto[] studentDtos = studentService.getAllStudent();

        for (StudentDto studentDto : studentDtos) {
            System.out.println(studentDto);
        }
    }
}
