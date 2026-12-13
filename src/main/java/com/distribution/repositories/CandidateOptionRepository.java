package com.distribution.repositories;

import com.distribution.entities.CandidateOption;
import com.distribution.entities.CandidateOptionId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidateOptionRepository extends JpaRepository<CandidateOption, CandidateOptionId> {
    List<CandidateOption> findAllByCandidateOptionId_CnpOrderByPriority(Long cnp);
}
