package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room implements Serializable {
    private int roomId;
    private int dormitoryId;
    private String roomNumber;
    private int capacity;
    private boolean occupied;
    private String genderRestriction;
}
