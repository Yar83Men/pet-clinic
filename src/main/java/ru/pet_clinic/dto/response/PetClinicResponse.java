package ru.pet_clinic.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PetClinicResponse {
    private Long id;
    private String name;
    private String owner;
    private int age;
    private String breed;
    private Double weight;
    private String enimalType;
}
