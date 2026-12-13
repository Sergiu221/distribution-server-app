package com.distribution.services;

import com.distribution.entities.Hall;
import com.distribution.repositories.HallRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HallServiceTest {

    @InjectMocks
    private HallsService hallsService;

    @Mock
    private HallRepository hallRepository;

    @BeforeEach
    public void init() {
        when(hallRepository.findAll()).thenReturn(retrieveHalls());
    }

    @Test
    public void testSelectHalls() {
        List<Hall> halls = hallsService.selectHalls(110);

        int value = 0;
        for (Hall hall : halls) {
            value = value + hall.getUtilizableSize();
        }

        assertEquals(120, value);
    }

    @Test
    public void testSelectHalls2() {
        when(hallRepository.findAll()).thenReturn(retrieveHalls2());
        List<Hall> halls = hallsService.selectHalls(27);

        int value = 0;
        for (Hall hall : halls) {
            value = value + hall.getUtilizableSize();
        }

        assertEquals(28, value);
    }

    private List<Hall> retrieveHalls() {
        List<Hall> halls = new ArrayList<>();
        halls.add(new Hall(1, "C201", 150, 100));
        halls.add(new Hall(2, "C202", 100, 60));
        halls.add(new Hall(3, "C203", 100, 60));
        return halls;
    }

    private List<Hall> retrieveHalls2() {
        List<Hall> halls = new ArrayList<>();
        halls.add(new Hall(1, "C201", 150, 10));
        halls.add(new Hall(2, "C202", 100, 12));
        halls.add(new Hall(3, "C203", 100, 10));
        halls.add(new Hall(4, "C204", 100, 6));
        return halls;
    }
}
