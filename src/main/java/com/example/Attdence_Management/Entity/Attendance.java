package com.example.Attdence_Management.Entity;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = { "user_id", "event_id" }))
public class Attendance {
    @Id
    private int id;
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Users student_id;
    @ManyToOne
    @JoinColumn(name = "e_id", nullable = false)
    private Event e_id;

    @Enumerated(EnumType.STRING)
    private Status status;
}
