package com.crud.studentManagementSystem.studentRepo;

import com.crud.studentManagementSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {
}

