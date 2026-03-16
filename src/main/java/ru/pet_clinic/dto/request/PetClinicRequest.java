package ru.pet_clinic.dto.request;

public record PetClinicRequest (
        String name,
        String owner,
        Integer age,
        String breed,
        Double weight,
        String animalType) {}
