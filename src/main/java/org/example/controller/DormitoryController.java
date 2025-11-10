package org.example.controller;

import org.example.model.Dormitory;
import org.example.service.DormitoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dormitories")
public class DormitoryController {

    private final DormitoryService dormitoryService = new DormitoryService();

    @GetMapping
    public List<Dormitory> getAllDormitories() {
        return dormitoryService.getAllDormitories();
    }

    @GetMapping("/{id}")
    public Dormitory getDormitoryById(@PathVariable int id) {
        return dormitoryService.getDormitoryById(id);
    }

    @PostMapping
    public boolean addDormitory(@RequestBody Dormitory dormitory) {
        return dormitoryService.addDormitory(dormitory);
    }

    @PutMapping
    public boolean updateDormitory(@RequestBody Dormitory dormitory) {
        return dormitoryService.updateDormitory(dormitory);
    }

    @DeleteMapping("/{id}")
    public boolean deleteDormitory(@PathVariable int id) {
        return dormitoryService.deleteDormitory(id);
    }

    @GetMapping("/search")
    public List<Dormitory> searchDormitories(@RequestParam String name) {
        return dormitoryService.searchDormitoriesByName(name);
    }
}