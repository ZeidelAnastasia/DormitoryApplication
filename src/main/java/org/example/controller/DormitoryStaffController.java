package org.example.controller;

import org.example.model.DormitoryStaff;
import org.example.service.DormitoryStaffService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class DormitoryStaffController {

    private final DormitoryStaffService staffService = new DormitoryStaffService();

    @GetMapping
    public List<DormitoryStaff> getAllStaff() {
        return staffService.getAllDormitoryStaff();
    }

    @GetMapping("/{id}")
    public DormitoryStaff getStaffById(@PathVariable int id) {
        return staffService.getDormitoryStaffById(id);
    }

    @PostMapping
    public boolean addStaff(@RequestBody DormitoryStaff staff) {
        return staffService.addDormitoryStaff(staff);
    }

    @PutMapping
    public boolean updateStaff(@RequestBody DormitoryStaff staff) {
        return staffService.updateDormitoryStaff(staff);
    }

    @DeleteMapping("/{id}")
    public boolean deleteStaff(@PathVariable int id) {
        return staffService.deleteDormitoryStaff(id);
    }

    @GetMapping("/login")
    public DormitoryStaff login(@RequestParam String email, @RequestParam String password) {
        return staffService.getDormitoryStaffByEmailAndPassword(email, password);
    }
}