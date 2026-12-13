package com.distribution.repositories;

import com.distribution.entities.AdmissionResult;
import com.distribution.utils.ListAllocationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdmissionResultRepository extends JpaRepository<AdmissionResult, Long> {
    List<AdmissionResult> findAllByListName(ListAllocationType listType);

    List<AdmissionResult> findAllByListNameIsNullOrListNameIsNot(ListAllocationType listAllocationType);
}
