package com.example.spristudent.Controler;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.spristudent.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {

    // Using ArrayList to store data (No DB)
    private List<Student> studentList = new ArrayList<>();


    //  ADD STUDENT (POST API)
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        studentList.add(student);
        return "Student Added Successfully";
    }


    //  GET ALL STUDENTS (GET API)
    @GetMapping
    public List<Student> getAllStudents() {
        return studentList;
    }


    //  GET STUDENT BY ID (GET API)
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {

        for (Student s : studentList) {
            if (s.getId() == id) {
                return ResponseEntity.ok(s);
            }
        }

        return ResponseEntity.status(404).body("Student Not Found");
    }


    //  DELETE STUDENT (DELETE API)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {

        for (Student s : studentList) {
            if (s.getId() == id) {
                studentList.remove(s);
                return ResponseEntity.ok("Student Deleted Successfully");
            }
        }

        return ResponseEntity.status(404).body("Student Not Found");
    }
}
