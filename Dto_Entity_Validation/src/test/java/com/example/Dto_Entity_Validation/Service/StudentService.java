package com.example.Dto_Entity_Validation.Service;

import com.example.Dto_Entity_Validation.Entity.Student;
import com.example.Dto_Entity_Validation.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    StudentRepository studentRepository;// objects of repo

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
public  Student createStudent(Student studentRequest) {
    studentRepository.save(studentRequest);
    return studentRequest;
}
}
