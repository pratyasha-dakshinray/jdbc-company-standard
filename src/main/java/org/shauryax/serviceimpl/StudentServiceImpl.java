package org.shauryax.serviceimpl;

import org.shauryax.dto.StudentDto;
import org.shauryax.entity.StudentEntity;
import org.shauryax.repositories.StudentRepository;
import org.shauryax.service.StudentService;

public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository =  new StudentRepository();

    @Override
    public void CreateStudent(StudentDto studentDto) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setId(studentDto.getStudId());
        studentEntity.setAge(studentDto.getStudAge());
        studentEntity.setName(studentDto.getStudName());

        StudentRepository.createStudent(studentEntity);

    }

    @Override
    public StudentDto GetStudentbyId(Integer StudentId) {
        StudentEntity studentEntity = StudentRepository.getStudentById();
        StudentDto studentDto = new StudentDto();
        studentDto.setStudId(studentEntity.getId());
        studentDto.setStudAge(studentEntity.getAge());
        studentDto.setStudName(studentEntity.getName());
        return studentDto;


    }

}
