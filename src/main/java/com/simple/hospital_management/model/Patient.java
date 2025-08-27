package com.simple.hospital_management.model;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {

    //id name,disae,blood gropu, mobile no, email ,room
    int patientId;
    String name;
    int age;
    String gender;
    String contactNumber;
    String address;
    String admissionDate;
    String dischargeDate;
    String diagnosis;
    String wardAssigned;
    int bedNumber;
    String doctorAssigned;

    // no need to used getter setter becuse we used lombok

}
