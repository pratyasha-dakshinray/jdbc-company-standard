package org.shauryax.controller;

import org.shauryax.dto.StudentDto;
import org.shauryax.service.StudentService;
import org.shauryax.service.serviceimpl.StudentServiceImpl;

public class GetStudentByIdController {

    private static StudentService studentService = new StudentServiceImpl();
    public static void main(String[] args) {

        int id = 0;

        StudentDto studentDto = studentService.GetStudentbyId(id);

        System.out.println("Set student id successfuly");

    }
}
