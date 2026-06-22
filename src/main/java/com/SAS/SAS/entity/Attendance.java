package com.SAS.SAS.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity


public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long roll_no;

    private LocalDate date;

    private  String status;
    @ManyToOne
    private Student student;

}
