package com.example.Dto_Entity_Validation.Controller;

import com.example.Dto_Entity_Validation.Entity.Student;
import com.example.Dto_Entity_Validation.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    //create
     public ResponseEntity<Student> create(@RequestBody Student student) {
  Student   studentResponse=   StudentService.createStudent(student);
         return ResponseEntity.ok(studentResponse);
     }
}
