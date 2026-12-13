package com.distribution.services;

import com.distribution.dtos.HallDto;
import com.distribution.entities.Hall;
import com.distribution.exceptions.ResourceNotConsistentData;
import com.distribution.exceptions.ResourceNotFoundException;
import com.distribution.repositories.HallRepository;
import com.distribution.transformers.HallsTransformer;
import org.apache.commons.lang3.mutable.MutableInt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HallsService {

    @Autowired
    private HallRepository hallRepository;

    @Autowired
    private HallsTransformer hallsTransformer;

    public List<HallDto> getAllHalls() {
        return hallsTransformer.toDTO(hallRepository.findAll());
    }

    public void createHall(HallDto hallDTO) {
        hallRepository.save(hallsTransformer.toEntity(hallDTO));
    }

    public HallDto getHallById(Integer id) {
        return hallsTransformer.toDTO(hallRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hall", "id", id)));
    }

    public HallDto updateHall(Integer id, HallDto hallDTO) {

        if (id != hallDTO.id()) {
            throw new ResourceNotConsistentData("Hall", "id", id, hallDTO.id());
        }

        hallRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hall", "id", id));
        return hallsTransformer.toDTO(hallRepository.save(hallsTransformer.toEntity(hallDTO)));
    }

    public void deleteHall(Integer id) {
        Hall entity = hallRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hall", "id", id));
        hallRepository.delete(entity);
    }

    public Integer totalSeatsAvailable() {
        Long result = hallRepository.findAll().stream().mapToLong(Hall::getUtilizableSize).sum();
        return result.intValue();
    }

    public List<Hall> selectHalls(Integer numberCandidates) {
        MutableInt bestValue = new MutableInt(Integer.MAX_VALUE);
        List<Hall> halls = hallRepository.findAll();
        List<Hall> result = new ArrayList<>();
        Map<Integer, List<Hall>> myMap = new HashMap<>();

        findSubset(halls, 0, 0, numberCandidates, result, myMap, bestValue);

        return myMap.get(bestValue.intValue());
    }

    private void findSubset(List<Hall> halls, int sum, int startIndex, Integer numberCandidates, List<Hall> solution,
            Map<Integer, List<Hall>> myMap, MutableInt bestValue) {

        if (numberCandidates == sum) {
            bestValue.setValue(sum);
            myMap.put(bestValue.intValue(), new ArrayList<Hall>(solution));
            solution.remove(solution.get(solution.size() - 1));
            return;
        }

        if (sum > numberCandidates && sum < bestValue.intValue()) {
            bestValue.setValue(sum);
            myMap.put(bestValue.intValue(), new ArrayList<Hall>(solution));
            solution.remove(solution.get(solution.size() - 1));
            return;
        } else {

            for (int i = startIndex; i < halls.size(); i++) {
                solution.add(halls.get(i));
                findSubset(halls, sum + halls.get(i).getUtilizableSize(), i + 1, numberCandidates, solution, myMap,
                        bestValue);
            }
            solution.clear();
        }
    }
}
