package com.crud.studentManagementSystem.controller;

import com.crud.studentManagementSystem.model.Student;
import com.crud.studentManagementSystem.studentRepo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {

    @Autowired
    StudentRepo repo;

    @GetMapping("student")
    public List<Student> getAllStudent(){
        List<Student> list = repo.findAll();
        return list;
    }

    @GetMapping("student/{id}")
    public Student getSudentById(@PathVariable("id") int id){
        return repo.findById(id).orElse(null);
    }

    @PostMapping("create")
    public void addStudent(@RequestBody Student student){
        repo.save(student);
    }

    @PutMapping("update/{id}")
    public Student updateStudent(@PathVariable("id") int id,
                                 @RequestBody Student updatedStudent){
        Optional<Student> existingStudentOptinal = repo.findById(id);
        if(existingStudentOptinal.isPresent()){
            Student existingStudent = existingStudentOptinal.get();
            existingStudent.setFirstName(updatedStudent.getFirstName());
            existingStudent.setLastName(updatedStudent.getLastName());
            existingStudent.setStudentClass(updatedStudent.getStudentClass());

            return repo.save(existingStudent);
        }else{
            return null;
        }
    }

    @DeleteMapping("delete/{id}")
    public void deleteSudent(@PathVariable("id") int id){
        if (repo.existsById(id)) {
            repo.deleteById(id);
        }
    }
}
