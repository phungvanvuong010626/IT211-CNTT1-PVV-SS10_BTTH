package org.example.btth_it211_ss10_phungvanvuong.controller;

import org.example.btth_it211_ss10_phungvanvuong.entity.Student;
import org.example.btth_it211_ss10_phungvanvuong.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/students")
public class StudentController {
    private StudentRepository studentRepository;

    @GetMapping
    public ResponseEntity<List<Student>> getALLStudent(){
        return ResponseEntity.ok(studentRepository.findALL());
    }

    @GetMapping("api/students/{id}")
    public ResponseEntity<Student>  getStudentById(Long id){
        Optional<Student> student = studentRepository.findById();
        
    }
}
