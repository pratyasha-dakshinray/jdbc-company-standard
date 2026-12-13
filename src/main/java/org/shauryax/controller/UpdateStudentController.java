package org.shauryax.controller;

import org.shauryax.dto.StudentDto;
import org.shauryax.service.StudentService;
import org.shauryax.service.serviceimpl.StudentServiceImpl;

public class UpdateStudentController {
    private static StudentService studentService = new StudentServiceImpl();

    public static void main(String[] args) {


        String name = "Anikaa";
        int age = 32;
        int id = 4;

        StudentDto studentDto = new StudentDto();
        studentDto.setStudId(id);
        studentDto.setStudName(name);
        studentDto.setStudAge(age);
        studentService.UpdateStudentInfo(studentDto);
        System.out.println("Upadated the student infos");
    }
}
