package com.distribution.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "candidate_options")
public class CandidateOption {

    @EmbeddedId
    private CandidateOptionId candidateOptionId;

    @Column
    private Integer priority;

    @JsonManagedReference("option")
    @ManyToOne(optional = false)
    @MapsId("cnp")
    @JoinColumn(name = "cnp", insertable = false)
    private Candidate candidate;
}
