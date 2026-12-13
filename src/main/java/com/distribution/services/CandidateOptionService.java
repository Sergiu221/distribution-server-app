package com.distribution.services;

import com.distribution.dtos.CandidateOptionDto;
import com.distribution.entities.Candidate;
import com.distribution.entities.CandidateOption;
import com.distribution.entities.CandidateOptionId;
import com.distribution.repositories.CandidateOptionRepository;
import com.distribution.transformers.CandidateOptionTransformer;
import com.distribution.utils.AdmissionOption;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateOptionService {
    private final CandidateOptionRepository candidateOptionRepository;
    private final CandidateOptionTransformer candidateOptionTransformer;

    @Autowired
    public CandidateOptionService(CandidateOptionRepository candidateOptionRepository,
            CandidateOptionTransformer candidateOptionTransformer) {
        this.candidateOptionRepository = candidateOptionRepository;
        this.candidateOptionTransformer = candidateOptionTransformer;
    }

    public List<CandidateOptionDto> getAllCandidatesOptions() {
        return candidateOptionTransformer.toDTO(candidateOptionRepository.findAll());
    }

    public void add(CandidateOptionDto candidateOptionDTO) {
        CandidateOption candidateOption = new CandidateOption();
        candidateOption.setCandidateOptionId(
                new CandidateOptionId(candidateOptionDTO.cnp(), candidateOptionDTO.admissionOption()));
        candidateOption.setCandidate(new Candidate(candidateOptionDTO.cnp()));
        candidateOption.setPriority(candidateOptionDTO.priority());
        candidateOptionRepository.save(candidateOption);
    }

    public CandidateOptionDto updateCandidateOption(Long cnp, CandidateOptionDto candidateOptionDTO) {
        CandidateOption candidateOption = candidateOptionRepository
                .findById(new CandidateOptionId(candidateOptionDTO.cnp(), candidateOptionDTO.admissionOption())).get();
        candidateOption.setPriority(candidateOptionDTO.priority());
        candidateOption.getCandidateOptionId().setAdmissionOption(candidateOptionDTO.admissionOption());
        return candidateOptionTransformer.toDTO(candidateOptionRepository.save(candidateOption));
    }

    public void deleteCandidateOption(Long cnp, AdmissionOption admissionOption) {
        candidateOptionRepository.deleteById(new CandidateOptionId(cnp, admissionOption));
    }
}
