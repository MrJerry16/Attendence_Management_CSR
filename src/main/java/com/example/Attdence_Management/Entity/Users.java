package com.example.Attdence_Management.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="users")
public class Users {
    @Id
    private Integer  user_id;
    @Column(nullable = false)
     private String name ;
     @Column(nullable = false)
     private String email;
     @Column(nullable =false)
     private String password;
     @Enumerated(EnumType.STRING)
     private Role role;

}
