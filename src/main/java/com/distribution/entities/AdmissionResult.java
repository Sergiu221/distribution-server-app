package com.distribution.entities;

import com.distribution.utils.ListAllocationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Table(name = "admission_results")
public class AdmissionResult implements Serializable, Comparable {

    @Id
    private Long cnp;

    @OneToOne
    @MapsId("cnp")
    @JoinColumn(name = "cnp")
    private Candidate candidate;

    @Column
    private Double testGrade;

    @Column
    private Double finalGrade;

    @Enumerated(EnumType.STRING)
    private ListAllocationType listName;

    @Override
    public int compareTo(Object o) {
        AdmissionResult obj = (AdmissionResult) o;

        if (this.finalGrade > obj.getFinalGrade()) {
            return -1;
        }

        if (this.finalGrade < obj.getFinalGrade()) {
            return 1;
        }

        if (this.testGrade > obj.getTestGrade()) {
            return -1;
        }

        if (this.testGrade < obj.getTestGrade()) {
            return 1;
        }

        return -1;
    }
}
