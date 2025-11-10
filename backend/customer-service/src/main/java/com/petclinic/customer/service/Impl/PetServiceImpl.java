package com.petclinic.customer.service.Impl;

import com.petclinic.customer.entity.Owner;
import com.petclinic.customer.entity.Pet;
import com.petclinic.customer.entity.PetType;
import com.petclinic.customer.exception.ResourceNotFoundException;
import com.petclinic.customer.repository.OwnerRepository;
import com.petclinic.customer.repository.PetRepository;
import com.petclinic.customer.service.PetService;
import com.petclinic.customer.dto.PetDetails;
import com.petclinic.customer.dto.PetRequest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@Transactional
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final OwnerRepository ownerRepository;

    public PetServiceImpl(PetRepository petRepository, OwnerRepository ownerRepository) {
        this.petRepository = petRepository;
        this.ownerRepository = ownerRepository;
    }

    @Override
    public List<PetType> getAllPetTypes() {
        return petRepository.findAllPetTypes();
    }

    @Override
    public Pet createPet(int ownerId, PetRequest petRequest) {
        Owner owner = ownerRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner " + ownerId + " not found"));

        Pet pet = new Pet();
        owner.addPet(pet);
        return savePetDetails(pet, petRequest);
    }

    @Override
    public void updatePet(int petId, PetRequest petRequest) {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new ResourceNotFoundException("Pet " + petId + " not found"));
        savePetDetails(pet, petRequest);
    }

    @Override
    public PetDetails getPetDetails(int petId) {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new ResourceNotFoundException("Pet " + petId + " not found"));
        return new PetDetails(pet);
    }

    private Pet savePetDetails(Pet pet, PetRequest petRequest) {
        pet.setName(petRequest.name());
        pet.setBirthDate(petRequest.birthDate());

        petRepository.findPetTypeById(petRequest.typeId())
                .ifPresent(pet::setType);

        log.info("Saving pet: {}", pet);
        return petRepository.save(pet);
    }
}
