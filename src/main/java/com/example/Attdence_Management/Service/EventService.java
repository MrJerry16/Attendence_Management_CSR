package com.example.Attdence_Management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Attdence_Management.Entity.Event;
import com.example.Attdence_Management.Entity.Users;
import com.example.Attdence_Management.Repository.EventRepo;
import com.example.Attdence_Management.Repository.UserRepo;
@Service
public class EventService {
@Autowired
private EventRepo event;
@Autowired
private UserRepo user;

public List<Event> getallEvents(){
    return event.findAll();

}
public Event createEvent(Event even,Integer adminId)
{
    Users  admin = user.findById(adminId).orElseThrow(()-> new RuntimeException("Admin not found "));
    even.setCreatedby(admin);
   return  event.save(even);
}
}
