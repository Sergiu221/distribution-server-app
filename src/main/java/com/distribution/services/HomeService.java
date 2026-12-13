package com.distribution.services;

import com.distribution.dtos.HomeDto;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.HallRepository;
import com.distribution.repositories.SupervisorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeService {
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private SupervisorRepository supervisorRepository;
    @Autowired
    private HallRepository hallRepository;

    public HomeDto getHomeView() {
        return new HomeDto(candidateRepository.count(), supervisorRepository.count(), hallRepository.count());
    }
}
