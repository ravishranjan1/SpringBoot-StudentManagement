package com.vidyajyoti.school;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public void registration(Student student){
        studentRepo.save(student);
    }

    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Student getStudent(Long id){
        return studentRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id "+id));
    }


    public Student patchUpdateStudent(Long id, Map<String, Object> updates){
        Student student = studentRepo.findById(id).orElseThrow(()-> new RuntimeException("Student not found with Id : "+id));
        updates.forEach((key, value) -> {
            switch (key) {
                case "fullName":
                    student.setFullName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                case "address":
                    student.setAddress((String) value);
                    break;
                case "password":
                    student.setPassword((String) value);
                    break;
                default:
                    throw new RuntimeException("Field not allowed: " + key);
            }
        });

        return studentRepo.save(student);
    }

    public List<Student> getAllStudentByName(String name){
        List<Student> students = studentRepo.findAllByFullName(name);
        if(students.isEmpty()){
            throw new IllegalArgumentException("Student not found by name : "+name);
        }
        return students;
    }


}
