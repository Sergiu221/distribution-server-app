package com.distribution.services;

import com.distribution.dtos.CandidateDto;
import com.distribution.entities.Candidate;
import com.distribution.entities.Category;
import com.distribution.exceptions.ResourceNotFoundException;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.CategoryRepository;
import com.distribution.transformers.CandidatesTransformer;
import com.distribution.utils.AdmissionType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatesService {
    private final CandidateRepository candidateRepository;
    private final CategoryRepository categoryRepository;
    private final CandidatesTransformer transformer;

    @Autowired
    public CandidatesService(CandidateRepository candidateRepository, CategoryRepository categoryRepository,
            CandidatesTransformer transformer) {
        this.candidateRepository = candidateRepository;
        this.categoryRepository = categoryRepository;
        this.transformer = transformer;
    }

    public List<CandidateDto> getAllCandidates() {
        return transformer.toDTO(candidateRepository.findAll());
    }

    public void createCandidate(CandidateDto candidateDTO) {
        Candidate candidate = new Candidate();
        candidate.setCnp(candidateDTO.cnp());
        candidate.setFirstName(candidateDTO.firstName());
        candidate.setLastName(candidateDTO.lastName());
        candidate.setHighSchool(candidateDTO.highSchool());
        candidate.setBacGrade(candidateDTO.bacGrade());
        candidate.setBacBestGrade(candidateDTO.bacBestGrade());
        candidate.setStatusExam(candidateDTO.statusExam());
        if (candidateDTO.categoryName() != null) {
            Category category = categoryRepository.findByName(candidateDTO.categoryName());
            candidate.setCategory(category);
        }
        candidateRepository.save(candidate);
    }

    public CandidateDto getCandidateByCnp(Long cnp) {
        return transformer.toDTO(candidateRepository.findByCnp(cnp)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate", "cnp", cnp)));
    }

    public CandidateDto updateCandidate(Long cnp, CandidateDto candidateDTO) {
        Candidate candidate = candidateRepository.findByCnp(cnp)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate", "cnp", cnp));
        candidate.setFirstName(candidateDTO.firstName());
        candidate.setLastName(candidateDTO.lastName());
        candidate.setHighSchool(candidateDTO.highSchool());
        candidate.setBacGrade(candidateDTO.bacGrade());
        candidate.setBacBestGrade(candidateDTO.bacBestGrade());
        candidate.setStatusExam(candidateDTO.statusExam());
        if (candidate.getCategory() != null && !candidate.getCategory().getName().equals(candidateDTO.categoryName())) {
            Category category = categoryRepository.findByName(candidateDTO.categoryName());
            candidate.setCategory(category);
        }
        return transformer.toDTO(candidateRepository.save(candidate));
    }

    public void deleteCandidate(Long cnp) {
        candidateRepository.deleteById(cnp);
    }

    public Integer totalCandidates() {
        return candidateRepository.findAllByCategory_AdmissionTypeNot(AdmissionType.OLIMPIC).size();
    }
}
