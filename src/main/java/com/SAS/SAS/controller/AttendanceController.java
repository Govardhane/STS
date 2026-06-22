package com.SAS.SAS.controller;

import com.SAS.SAS.entity.Attendance;
import com.SAS.SAS.entity.Student;
import com.SAS.SAS.service.AttendanceService;
import com.SAS.SAS.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    // ✅ POST (Save single Attendance)
    @PostMapping
    public Attendance createAttendance(@RequestBody Attendance attendance) {
        return attendanceService.saveAttendance(attendance);
    }

    // ✅ POST (Save MULTIPLE Attendance records at once)
    // This is what the "Mark Attendance" form on the frontend calls.
    @PostMapping("/bulk")
    public List<Attendance> createBulkAttendance(@RequestBody List<Map<String, Object>> data) {
        List<Attendance> list = new ArrayList<>();

        for (Map<String, Object> item : data) {
            Long studentId = Long.valueOf(item.get("studentId").toString());
            String status = item.get("status").toString();
            String dateStr = item.get("date").toString();

            Student student = studentService.getStudentById(studentId);

            Attendance attendance = new Attendance();
            attendance.setStudent(student);
            attendance.setStatus(status);
            attendance.setDate(LocalDate.parse(dateStr));

            list.add(attendanceService.saveAttendance(attendance));
        }

        return list;
    }

    // ✅ GET ALL
    @GetMapping
    public List<Attendance> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public Attendance getAttendanceById(@PathVariable Long id) {
        return attendanceService.getAttendanceById(id);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return "Attendance deleted successfully";
    }
}