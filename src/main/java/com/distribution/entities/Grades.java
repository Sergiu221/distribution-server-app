package com.distribution.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Grades {

    @Id
    private Long cnp;

    @JsonManagedReference("grades")
    @OneToOne
    @MapsId("cnp")
    @JoinColumn(name = "cnp")
    private Candidate candidate;

    @Column
    private Double firstGrade;

    @Column
    private String nameProfessorOne;

    @Column
    private Double secondGrade;

    @Column
    private String nameProfessorTwo;
}
