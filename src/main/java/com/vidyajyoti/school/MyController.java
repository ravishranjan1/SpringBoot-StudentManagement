package com.vidyajyoti.school;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@CrossOrigin("*")
public class MyController {

    @GetMapping("/")
    public ResponseEntity<?> test(){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Tested Ok");
    }

    @Autowired
    StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<?> registration(@RequestBody Student student){
        try {
            studentService.registration(student);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Registration successfully completed");
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fail");
        }
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    @PatchMapping("/students/{id}")
    public ResponseEntity<Student> patchUpdateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Student updatedStudent = studentService.patchUpdateStudent(id, updates);
        return ResponseEntity.ok(updatedStudent);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Long id){
        try {
            Student student = studentService.getStudent(id);
            return ResponseEntity.status(HttpStatus.FOUND).body(student);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fail");
        }
    }

    @GetMapping("/studentInfo")
    public String getStudents(){
        return "students.html";
    }
    @GetMapping("/registerStudent")
    public String registerStudent(){
        return "register.html";
    }

    @GetMapping("/student/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name){
        try{
            List<Student> students = studentService.getAllStudentByName(name);
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Not Found");
        }
    }

}
