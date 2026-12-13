package com.distribution.entities;

import com.distribution.utils.AdmissionOption;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class CandidateOptionId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column
    private Long cnp;

    @Column
    @Enumerated(EnumType.STRING)
    private AdmissionOption admissionOption;
}
