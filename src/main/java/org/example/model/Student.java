package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student implements Serializable {
    private static final long serialVersionUID = 52L;
    private int studentId;
    private String firstName;
    private String lastName;
    private Date birthDate;
    private String faculty;
    private int course;
    private String phoneNumber;
    private String email;
    private String gender;
    private String password;
    private String group;
    private String patronymic;
    private int roomId;
    private int benefitId;
}
