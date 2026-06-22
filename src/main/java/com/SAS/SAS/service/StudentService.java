package com.SAS.SAS.service;

import com.SAS.SAS.entity.Student;
import com.SAS.SAS.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor   // ✅ yaha @ lagana zaroori hai
public class StudentService {

    private final StudentRepository studentRepository;

    // Save Student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }


    public List<Student> getAllStudents() {
      return studentRepository.findAll();
  }


    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }


    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}