package com.example.crudSpringBootDemo.controller;


import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService= studentService;
    }

//    create student
    @PostMapping
    public ResponseEntity<Student> CreateStudent(@RequestBody Student student){
        Student createdStudent = studentService.createdStudent(student);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

//    get one student
    @GetMapping("/{id}")
    public ResponseEntity<Student> GetOneStudent(@PathVariable Long id){
        Student getStudent = StudentService.getOneStudent(id);

        if (getStudent == null){
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(getStudent);
    }

    //    get all student
    @GetMapping("/")
    public ResponseEntity<List<Student>> GetAllStudent(){
        List<Student> getStudent = StudentService.getAllStudent();

        if (getStudent == null){
            return ResponseEntity.notFound().build();
        }

        return  ResponseEntity.ok(getStudent);
    }

    //    update student
    @PutMapping("/{id}")
    public ResponseEntity<Student> UpdateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student updatedStudent = studentService.updateStudent(id, student);

        if (updatedStudent == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);

        if (isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }

//    soft delete
    @PatchMapping("/{id}")
    public ResponseEntity<String> softDeleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.softDeleteStudent(id);

        if (isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }
}
