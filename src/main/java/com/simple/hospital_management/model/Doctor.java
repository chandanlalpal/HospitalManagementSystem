package com.simple.hospital_management.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    private int id;
    private String name;
    private String email;
   private String specification;
    private String gender;



}
