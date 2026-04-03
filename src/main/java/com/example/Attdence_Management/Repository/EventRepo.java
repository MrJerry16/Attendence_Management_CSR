package com.example.Attdence_Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Attdence_Management.Entity.Event;

public interface EventRepo extends JpaRepository<Event,Integer> {

}
