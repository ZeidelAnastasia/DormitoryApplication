package org.example.controller;

import org.example.model.Benefit;
import org.example.service.BenefitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/benefits")
public class BenefitController {

    private final BenefitService benefitService = new BenefitService();

    @GetMapping
    public List<Benefit> getAllBenefits() {
        return benefitService.getAllBenefits();
    }

    @PostMapping
    public boolean addBenefit(@RequestBody Benefit benefit) {
        return benefitService.addBenefit(benefit);
    }

    @PutMapping
    public boolean updateBenefit(@RequestBody Benefit benefit) {
        return benefitService.updateBenefit(benefit);
    }

    @DeleteMapping("/{id}")
    public boolean deleteBenefit(@PathVariable int id) {
        return benefitService.deleteBenefit(id);
    }

    @GetMapping("/search")
    public List<Benefit> searchBenefits(@RequestParam String name) {
        return benefitService.searchBenefitsByName(name);
    }
}