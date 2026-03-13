package ru.pet_clinic.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "pet")
public class PetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "owner", nullable = false, length = 50)
    private String owner;

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "breed",  nullable = false, length = 50)
    private String breed;

    @Column(name = "weight",  nullable = false, length = 10, scale = 2)
    private Double weight;

    @Column(name = "enimalType",  nullable = false, length = 20)
    private String enimalType;
}
