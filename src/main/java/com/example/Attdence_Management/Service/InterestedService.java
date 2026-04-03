package com.example.Attdence_Management.Service;

import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Attdence_Management.Entity.Action;
import com.example.Attdence_Management.Entity.Event;
import com.example.Attdence_Management.Entity.EventInterest;
import com.example.Attdence_Management.Entity.Users;
import com.example.Attdence_Management.Repository.EventInterestRepo;
import com.example.Attdence_Management.Repository.EventRepo;
import com.example.Attdence_Management.Repository.UserRepo;

@Service
public class InterestedService {
@Autowired
private EventInterestRepo intrestrepo;
@Autowired
private UserRepo userrepo;
@Autowired
private EventRepo eventrepo;



public EventInterest showInterest(Integer userId, Integer eventId, String action )
{
    Users user = userrepo.findById(userId).orElseThrow(()-> new RuntimeException("User not found "));

    Event event= eventrepo.findById(eventId).orElseThrow(()->new  RuntimeException("Event not Found"));
    EventInterest interest = new EventInterest(); 
    interest.setStudents_id(user);
    interest.setE_id(event);
    interest.setAction(Action.valueOf(action));    
    
    return intrestrepo.saveAndFlush(interest);
}
}
