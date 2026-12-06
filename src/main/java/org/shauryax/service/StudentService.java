package org.shauryax.service;

import org.shauryax.dto.StudentDto;

public interface StudentService {
    //Create or insert student information into db.

    public void CreateStudent(StudentDto studentDto);

    // Find student information by student id.

    public StudentDto GetStudentbyId(Integer StudentId);

    //Find all student information.



    //Update student information by student id.



    //Delete student information by student id.

}
