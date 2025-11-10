package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckIn implements Serializable {
    private int checkinId;
    private int studentId;
    private int roomId;
    private Date checkinDate;
    private Date checkoutDate;
}
