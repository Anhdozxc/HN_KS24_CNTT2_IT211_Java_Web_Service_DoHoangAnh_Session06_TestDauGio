package com.example.hnk24cntt2_dohoanganh_kiemtrathuchanhsession07.controller;

import com.example.hnk24cntt2_dohoanganh_kiemtrathuchanhsession07.entity.Student;
import com.example.hnk24cntt2_dohoanganh_kiemtrathuchanhsession07.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        if (student.getFullName() == null || student.getEmail() == null) {
            return ResponseEntity.badRequest().build();
        }
        Student savedStudent = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Optional<Student> opt = studentRepository.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Student existingStudent = opt.get();
        existingStudent.setFullName(studentDetails.getFullName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setGpa(studentDetails.getGpa());

        return ResponseEntity.ok(studentRepository.save(existingStudent));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Student> patchStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Optional<Student> opt = studentRepository.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Student existingStudent = opt.get();
        if (updates.containsKey("fullName")) {
            existingStudent.setFullName((String) updates.get("fullName"));
        }
        if (updates.containsKey("email")) {
            existingStudent.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("gpa")) {
            existingStudent.setGpa(Double.valueOf(updates.get("gpa").toString()));
        }
        return ResponseEntity.ok(studentRepository.save(existingStudent));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
