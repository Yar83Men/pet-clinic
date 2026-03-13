package ru.pet_clinic.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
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
}
