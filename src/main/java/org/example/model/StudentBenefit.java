package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentBenefit implements Serializable {
    private int studentBenefitId;
    private int studentId;
    private int benefitId;
}
