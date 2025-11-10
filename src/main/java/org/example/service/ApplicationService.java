package org.example.service;

import lombok.Data;

@Data
public class ApplicationService {
    private final StudentService studentService;
    private final DormitoryService dormitoryService;
    private final RoomService roomService;
    private final AccommodationApplicationService accommodationApplicationService;
    private final CheckInService checkInService;
    private final DormitoryStaffService dormitoryStaffService;
    private final BenefitService benefitService;
    private final StudentBenefitService studentBenefitService;
}
