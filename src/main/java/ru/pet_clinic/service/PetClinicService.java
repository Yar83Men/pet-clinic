package ru.pet_clinic.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.pet_clinic.dto.request.PetClinicRequest;
import ru.pet_clinic.entity.PetClinicEntity;
import ru.pet_clinic.repository.PetClinicRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PetClinicService {
    private final PetClinicRepository petClinicRepository;

    public List<PetClinicEntity> findAll(){
        return petClinicRepository.findAll();
    }

    public PetClinicEntity findById(Long id){
        return petClinicRepository.findById(id).orElse(null);
    }

    public PetClinicEntity create(PetClinicRequest request) {
        return petClinicRepository.save(update(request));
    }

    private PetClinicEntity update(PetClinicRequest pet) {
        return PetClinicEntity.builder()
                .age(pet.age())
                .name(pet.name())
                .animalType(pet.animalType())
                .breed(pet.breed())
                .owner(pet.owner())
                .weight(pet.weight())
                .build();
    }
}
