package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DormitoryStaff implements Serializable {
    private int staffId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String password;
}
