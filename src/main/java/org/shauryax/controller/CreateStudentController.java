package org.shauryax.controller;

import org.shauryax.dto.StudentDto;
import org.shauryax.service.StudentService;
import org.shauryax.service.serviceimpl.StudentServiceImpl;

public class CreateStudentController {

    private static StudentService studentService = new StudentServiceImpl();
    public static void main(String[] args) {


        StudentDto studentDto = new StudentDto();
        studentDto.setStudId(8);
        studentDto.setStudName("Anika");
        studentDto.setStudAge(18);
        studentService.CreateStudent(studentDto);
        System.out.println("Set the student infos");

    }
}
