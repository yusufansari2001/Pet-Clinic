package com.petclinic.customer.controller;

import com.petclinic.customer.dto.PetRequest;
import com.petclinic.customer.dto.PetDetails;
import com.petclinic.customer.entity.PetType;
import com.petclinic.customer.entity.Pet;
import com.petclinic.customer.service.PetService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    private static final Logger log = LoggerFactory.getLogger(PetController.class);

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    // ✅ Get all Pet Types
    @GetMapping("/types")
    public ResponseEntity<List<PetType>> getPetTypes() {
        List<PetType> petTypes = petService.getAllPetTypes();
        return ResponseEntity.ok(petTypes);
    }

    // ✅ Create a new Pet for a given Owner
    @PostMapping("/owners/{ownerId}")
    public ResponseEntity<Pet> createPet(
            @PathVariable @Min(1) int ownerId,
            @Valid @RequestBody PetRequest petRequest) {

        Pet createdPet = petService.createPet(ownerId, petRequest);
        log.info("Created new pet with ID {}", createdPet.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPet);
    }

    // ✅ Update an existing Pet
    @PutMapping("/{petId}")
    public ResponseEntity<Void> updatePet(
            @PathVariable @Min(1) int petId,
            @Valid @RequestBody PetRequest petRequest) {

        petService.updatePet(petId, petRequest);
        log.info("Updated pet with ID {}", petId);
        return ResponseEntity.noContent().build();
    }

    // ✅ Get Pet by ID
    @GetMapping("/{petId}")
    public ResponseEntity<PetDetails> getPetById(@PathVariable @Min(1) int petId) {
        PetDetails petDetails = petService.getPetDetails(petId);
        return ResponseEntity.ok(petDetails);
    }
}
