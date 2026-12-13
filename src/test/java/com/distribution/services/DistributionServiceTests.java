package com.distribution.services;

import com.distribution.entities.Candidate;
import com.distribution.entities.Category;
import com.distribution.entities.Hall;
import com.distribution.models.Element;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.CategoryRepository;
import com.distribution.repositories.DistributionRepository;
import com.distribution.repositories.HallRepository;
import com.distribution.transformers.CandidatesTransformer;
import com.distribution.transformers.CategoriesTransformer;
import com.distribution.utils.AdmissionType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DistributionServiceTests {
    @Mock
    private CandidateRepository candidateRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private HallRepository hallRepository;
    @Mock
    private DistributionRepository distributionRepository;
    @Mock
    private CandidatesTransformer candidatesTransformer;
    @Mock
    private CategoriesTransformer categoriesTransformer;
    @InjectMocks
    private HallsService hallsService;
    private DistributionService distributionService;

    @BeforeEach
    public void init() {
        CandidatesService candidatesService = new CandidatesService(candidateRepository, categoryRepository,
                candidatesTransformer);
        CategoryService categoryService = new CategoryService(categoryRepository, candidateRepository,
                categoriesTransformer);
        distributionService = new DistributionService(candidatesService, categoryService, hallsService,
                distributionRepository);
    }

    @Test
    public void testIsSufficientSeatsForExam() {
        when(candidateRepository.findAllByCategory_AdmissionTypeNot(AdmissionType.OLIMPIC))
                .thenReturn(retrieveCandidates());
        when(hallRepository.findAll()).thenReturn(retrieveHalls());
        Assertions.assertTrue(distributionService.isSufficientSeatsForExam());
    }

    @Test
    public void testFillSet() {
        when(candidateRepository.findAllByCategory_AdmissionTypeNot(AdmissionType.OLIMPIC))
                .thenReturn(retrieveCandidates());
        when(hallRepository.findAll()).thenReturn(retrieveHalls());
        when(categoryRepository.findAllByAdmissionType(AdmissionType.ADMITERE)).thenReturn(retrieveCategories());
        when(candidateRepository.findAllByCategory_Id(1)).thenReturn(retrieveCandidates().subList(1, 2));
        SortedSet<Element> table = distributionService.fillSet();
        Assertions.assertEquals(1, table.size());
    }

    private List<Hall> retrieveHalls() {
        List<Hall> halls = new ArrayList<>();
        halls.add(new Hall(1, "C201", 6, 10));
        halls.add(new Hall(2, "C202", 5, 10));
        halls.add(new Hall(3, "C203", 4, 8));
        return halls;
    }

    private List<Category> retrieveCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category(1, "Category1", "", "", AdmissionType.ADMITERE));
        categories.add(new Category(2, "Category2", "", "", AdmissionType.ADMITERE));
        return categories;
    }

    private List<Candidate> retrieveCandidates() {
        Category category1 = new Category(1, "", "", "", AdmissionType.ADMITERE);
        Category category2 = new Category(2, "", "", "", AdmissionType.ADMITERE);
        List<Candidate> candidates = new ArrayList<>();
        candidates.add(new Candidate(123L, "FirstName1", "", category1, ""));
        candidates.add(new Candidate(133L, "FirstName2", "", category2, ""));
        return candidates;
    }
}
