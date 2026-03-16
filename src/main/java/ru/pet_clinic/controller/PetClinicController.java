package ru.pet_clinic.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.pet_clinic.dto.request.PetClinicRequest;
import ru.pet_clinic.entity.PetClinicEntity;
import ru.pet_clinic.service.PetClinicService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
@RequiredArgsConstructor
public class PetClinicController {
    private final PetClinicService petClinicService;

    @GetMapping("/hello")
    public String hello(){
        return "Hello World!";
    }

    @GetMapping("/pets")
    public ResponseEntity<List<PetClinicEntity>> findAll(){
        return ResponseEntity.ok(petClinicService.findAll());
    }

    @GetMapping("/pet/{id}")
    public ResponseEntity<PetClinicEntity> find(@PathVariable(name = "id") Long id){
        return ResponseEntity.ok(petClinicService.findById(id));
    }

    @PostMapping("/pet")
    public PetClinicEntity create(@RequestBody PetClinicRequest pet){
        return petClinicService.create(pet);
    }
}
