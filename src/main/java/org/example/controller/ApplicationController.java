package org.example.controller;

import org.example.model.AccommodationApplication;
import org.example.service.AccommodationApplicationService;
import org.example.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final AccommodationApplicationService applicationService = new AccommodationApplicationService();

    @GetMapping
    public List<AccommodationApplication> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @GetMapping("/{id}")
    public AccommodationApplication getApplicationById(@PathVariable int id) {
        return applicationService.getApplicationById(id);
    }

    @PostMapping
    public boolean addApplication(@RequestBody AccommodationApplication application) {
        return applicationService.addApplication(application);
    }

    @PutMapping
    public boolean updateApplication(@RequestBody AccommodationApplication application) {
        return applicationService.updateApplication(application);
    }

    @DeleteMapping("/{id}")
    public boolean deleteApplication(@PathVariable int id) {
        return applicationService.deleteApplication(id);
    }
}