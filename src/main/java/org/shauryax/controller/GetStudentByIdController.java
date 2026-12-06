package org.shauryax.controller;

import org.shauryax.dto.StudentDto;
import org.shauryax.service.StudentService;
import org.shauryax.serviceimpl.StudentServiceImpl;

public class GetStudentByIdController {
//Here the parent class studentservice is acting as the reference for studentserviceimpl.
    private static StudentService studentService = new StudentServiceImpl();
    public static void main(String[] args) {

        int id = 1;

        StudentDto studentDto = studentService.GetStudentbyId(id);

        System.out.println("Student Id: " + studentDto.getStudId());
        System.out.println("Student Name: " + studentDto.getStudName());
        System.out.println("Student Age: " + studentDto.getStudAge());
        System.out.println("Set student id");

    }
}
