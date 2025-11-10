package com.petclinic.customer.dto;

import com.petclinic.customer.entity.Pet;
import com.petclinic.customer.entity.PetType;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record PetDetails(
        Integer id,
        String name,
        String owner,
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate birthDate,
        PetType type
) {
    public PetDetails(Pet pet) {
        this(
                pet.getId(),
                pet.getName(),
                pet.getOwner().getFirstName() + " " + pet.getOwner().getLastName(),
                pet.getBirthDate(),
                pet.getType()
        );
    }
}
