package org.shauryax.service.serviceimpl;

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

        studentRepository.createStudent(studentEntity);

    }

    @Override
    public StudentDto GetStudentbyId(Integer StudentId) {
        StudentEntity studentEntity = studentRepository.getStudentById(StudentId);
        StudentDto studentDto = new StudentDto();
        studentDto.setStudId(studentEntity.getId());
        studentDto.setStudAge(studentEntity.getAge());
        studentDto.setStudName(studentEntity.getName());
        return studentDto;


    }

    @Override
    public void deleteStudentByID(int id) {
        studentRepository.deleteStudentInfoById(id);
    }

    @Override
    public void UpdateStudentInfo(StudentDto studentDto) {

        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setId(studentDto.getStudId());
        studentEntity.setAge(studentDto.getStudAge());
        studentEntity.setName(studentDto.getStudName());
        studentRepository.updateStudentInfo(studentEntity);

    }


    @Override
    public StudentDto[] getAllStudent() {

        StudentEntity[] studentEntitys =
                studentRepository.getAllStudentInfo();

        StudentDto[] studentDtos =
                new StudentDto[studentEntitys.length];

        for (int i = 0; i < studentEntitys.length; i++) {

            StudentEntity studentEntity = studentEntitys[i];

            if (studentEntity != null) {

                StudentDto studentDto = new StudentDto();

                studentDto.setStudId(studentEntity.getId());
                studentDto.setStudAge(studentEntity.getAge());
                studentDto.setStudName(studentEntity.getName());

                studentDtos[i] = studentDto;
            }
        }

        return studentDtos;
    }


}
