package com.example.Attdence_Management.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Attdence_Management.Service.EventService;


@RestController
public class EventController {
    @Autowired
   private  EventService eventService;

   @PostMapping("path")
   public String postMethodName(@RequestBody String entity) {
       //TODO: process POST request
       
       return entity;
   }
   
    

}
