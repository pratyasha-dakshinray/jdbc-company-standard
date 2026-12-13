package org.shauryax.controller;

import org.shauryax.service.StudentService;
import org.shauryax.service.serviceimpl.StudentServiceImpl;

public class DeleteStudentByIdController {
    public static StudentService studentService = new StudentServiceImpl();

    public static void main(String[] args) {
        int id = 1;
        studentService.deleteStudentByID(id);
        System.out.println(id + " id is deleted");
    }
}
