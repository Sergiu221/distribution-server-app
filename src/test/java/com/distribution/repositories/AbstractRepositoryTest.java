package com.distribution.repositories;

import com.distribution.TestcontainersConfiguration;
import com.distribution.database.DbInit;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Import(TestcontainersConfiguration.class)
abstract class AbstractRepositoryTest {
    @MockitoBean
    DbInit dbInit;
}
