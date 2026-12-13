package com.distribution.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class DistributionId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "cnp_candidate")
    private Long candidateCnp;

    @Column(name = "id_hall")
    private Integer hallId;
}
