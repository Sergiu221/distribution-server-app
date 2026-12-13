package com.distribution.repositories;

import com.distribution.entities.Hall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@ActiveProfiles("test")
public class HallsRepositoryIntegrationTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private HallRepository hallRepository;

    @BeforeEach
    public void init() {
        entityManager.persist(new Hall("Sala1", 60, 30));
        entityManager.persist(new Hall("Sala2", 50, 25));
        entityManager.flush();
    }

    @Test
    public void testFindByIdOnHallsRepository() {
        Hall found = hallRepository.findById(1).get();
        assertEquals(1, found.getId().intValue());
    }

    @Test
    public void testDeleteByIdOnHallsRepository() {
        int totalNrOfHalls = hallRepository.findAll().size();
        hallRepository.deleteById(3);
        assertEquals(totalNrOfHalls - 1, hallRepository.findAll().size());
    }
}
