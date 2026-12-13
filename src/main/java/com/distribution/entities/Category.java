package com.distribution.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.distribution.utils.AdmissionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "categories")
public class Category implements Comparable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer id;

    @Column
    private String name;

    @Column
    private String discipline;

    @Column
    private String language;

    @Enumerated(EnumType.STRING)
    private AdmissionType admissionType;

    @JsonManagedReference("category")
    @OneToMany(mappedBy = "category")
    private List<Candidate> candidateEntities = new ArrayList<>();

    public Category(Integer id, String name, String discipline, String language, AdmissionType admissionType) {
        this.id = id;
        this.name = name;
        this.discipline = discipline;
        this.language = language;
        this.admissionType = admissionType;
    }

    @Override
    public int compareTo(Object o) {
        Category category = (Category) o;
        int sizeCompare = category.getCandidateEntities().size() - this.candidateEntities.size();
        if (sizeCompare == 0) {
            return this.id.compareTo(category.getId());
        }
        return sizeCompare;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category)) return false;
        Category that = (Category) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
