package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccommodationApplication implements Serializable {
    private int applicationId;
    private int studentId;
    private int dormitoryId;
    private String applicationDate;
    private String status;
    private boolean propysk;
    private String type_applic;
    private int room_id;
    private String studentName;
    private String benefit;
}
