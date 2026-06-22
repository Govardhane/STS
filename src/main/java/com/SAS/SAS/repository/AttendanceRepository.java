package com.SAS.SAS.repository;

import com.SAS.SAS.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface AttendanceRepository extends JpaRepository<Attendance,Long> {
}
