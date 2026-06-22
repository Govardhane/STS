package com.SAS.SAS.controller;

import com.SAS.SAS.entity.Student;
import com.SAS.SAS.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin("*")
public class StudentController {

    private final StudentService studentService;

    // ✅ Add Student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // ✅ Get All Students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // ✅ Get By ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // ✅ Delete Student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }

    // ❌ REMOVED: markAttendance() — this duplicated/conflicted with
    // AttendanceController's logic and used the wrong request shape.
    // Attendance is now handled entirely by AttendanceController
    // (POST /api/attendance for a single record, POST /api/attendance/bulk
    // for the whole class at once).
}