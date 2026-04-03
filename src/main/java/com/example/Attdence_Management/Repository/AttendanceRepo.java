package com.example.Attdence_Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Attdence_Management.Entity.Attendance;

public interface AttendanceRepo extends JpaRepository<Attendance,Integer> {

}
