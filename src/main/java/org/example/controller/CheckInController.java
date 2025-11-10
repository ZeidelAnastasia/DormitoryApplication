package org.example.controller;

import org.example.model.CheckIn;
import org.example.service.CheckInService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checkins")
public class CheckInController {

    private final CheckInService checkInService = new CheckInService();

    @GetMapping
    public List<CheckIn> getAllCheckIns() {
        return checkInService.getAllCheckIns();
    }

    @GetMapping("/{id}")
    public CheckIn getCheckInById(@PathVariable int id) {
        return checkInService.getCheckInById(id);
    }

    @PostMapping
    public boolean addCheckIn(@RequestBody CheckIn checkIn) {
        return checkInService.addCheckIn(checkIn);
    }

    @PutMapping
    public boolean updateCheckIn(@RequestBody CheckIn checkIn) {
        return checkInService.updateCheckIn(checkIn);
    }

    @DeleteMapping("/{id}")
    public boolean deleteCheckIn(@PathVariable int id) {
        return checkInService.deleteCheckIn(id);
    }
}