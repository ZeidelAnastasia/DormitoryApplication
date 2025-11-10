package org.example.controller;

import org.example.model.StudentBenefit;
import org.example.service.StudentBenefitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-benefits")
public class StudentBenefitController {

    private final StudentBenefitService studentBenefitService = new StudentBenefitService();

    @GetMapping
    public List<StudentBenefit> getAllStudentBenefits() {
        return studentBenefitService.getAllStudentBenefits();
    }

    @PostMapping
    public boolean addStudentBenefit(@RequestBody StudentBenefit studentBenefit) {
        return studentBenefitService.addStudentBenefit(studentBenefit);
    }

    @DeleteMapping("/{id}")
    public boolean deleteStudentBenefit(@PathVariable int id) {
        return studentBenefitService.deleteStudentBenefit(id);
    }

    @GetMapping("/student/{studentId}")
    public List<StudentBenefit> getBenefitsByStudent(@PathVariable int studentId) {
        return studentBenefitService.searchStudentBenefitsByStudentId(studentId);
    }
}