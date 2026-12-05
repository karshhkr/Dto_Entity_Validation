package com.example.Dto_Entity_Validation.Repository;

import com.example.Dto_Entity_Validation.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
