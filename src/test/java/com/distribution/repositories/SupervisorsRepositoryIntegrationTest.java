package com.distribution.repositories;

import com.distribution.entities.Supervisor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@ActiveProfiles("test")
public class SupervisorsRepositoryIntegrationTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private SupervisorRepository supervisorRepository;

    @BeforeEach
    public void init() {
        Supervisor entity = new Supervisor();
        entity.setFirstName("Supervisor1");
        entity.setLastName("LastName1");
        entityManager.persist(entity);

        Supervisor entity2 = new Supervisor();
        entity2.setFirstName("Supervisor2");
        entity2.setLastName("LastName2");
        entityManager.persist(entity2);

        entityManager.flush();
    }

    @Test
    public void testFindByNameOnHallsRepository() {
        Supervisor found = supervisorRepository.findByFirstName("Supervisor1").get();
        assertEquals("Supervisor1", found.getFirstName());
    }

    @Test
    public void testDeleteByNameOnHallsRepository() {
        int totalNrOfHalls = supervisorRepository.findAll().size();
        supervisorRepository.deleteByFirstName("Supervisor1");
        assertEquals(totalNrOfHalls - 1, supervisorRepository.findAll().size());
    }
}
