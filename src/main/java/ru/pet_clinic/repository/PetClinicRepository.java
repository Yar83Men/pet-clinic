package ru.pet_clinic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.pet_clinic.entity.PetClinicEntity;

@Repository
public interface PetClinicRepository extends JpaRepository<PetClinicEntity, Long> {
}
