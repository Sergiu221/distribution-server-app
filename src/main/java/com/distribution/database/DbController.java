package com.distribution.database;

import com.distribution.repositories.ApplicationStateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
public class DbController {
    @Autowired
    private ApplicationStateRepository applicationStateRepository;

    @GetMapping("/data_base")
    public ApplicationState getApplicationState() {
        return applicationStateRepository.findById(1).get();
    }

    @PostMapping("/data_base")
    public void setApplicationState(@Validated @RequestBody ApplicationState applicationState) {
        ApplicationState entity = applicationStateRepository.findById(1).get();
        entity.setIsDistributed(applicationState.getIsDistributed());
        entity.setIsDistributedFinalized(applicationState.getIsDistributedFinalized());
        entity.setIsExamFinish(applicationState.getIsExamFinish());
        entity.setIsImportedResources(applicationState.getIsImportedResources());
        applicationStateRepository.save(entity);
    }
}
