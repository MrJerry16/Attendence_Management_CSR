package com.example.Attdence_Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Attdence_Management.Entity.Users;

public interface UserRepo extends JpaRepository<Users,Integer >{

}
