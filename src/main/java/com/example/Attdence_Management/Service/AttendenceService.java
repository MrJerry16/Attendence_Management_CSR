package com.example.Attdence_Management.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.security.autoconfigure.SecurityProperties;
import org.springframework.stereotype.Service;

import com.example.Attdence_Management.Entity.Attendance;
import com.example.Attdence_Management.Entity.Event;
import com.example.Attdence_Management.Entity.Status;
import com.example.Attdence_Management.Entity.Users;
import com.example.Attdence_Management.Repository.AttendanceRepo;
import com.example.Attdence_Management.Repository.EventRepo;
import com.example.Attdence_Management.Repository.UserRepo;

@Service
public class AttendenceService {
@Autowired
private AttendanceRepo attendencerepo;
@Autowired
private UserRepo userRepo ;
@Autowired
private EventRepo eventrepo;

public Attendance markattendance(Integer student_id,Integer event_id,Integer Cr_id,String status){
    Users student =userRepo.findById(student_id).orElseThrow(()-> new RuntimeException("Student not found "));
    Event event = eventrepo.findById(event_id).orElseThrow(()-> new RuntimeException("EVent not found"));
    Users cr= userRepo.findById(Cr_id).orElseThrow(()-> new RuntimeException("no cr found "));
    if(!cr.getRole().name().equalsIgnoreCase("CR")){
        throw new  RuntimeException("only cr can mark attendence");
    }
    Attendance attendance = new Attendance();
    attendance.setStudent_id(student);
    attendance.setE_id(event);
    attendance.setStatus(Status.valueOf(status));
    return attendencerepo.save(attendance) ;
}
}
