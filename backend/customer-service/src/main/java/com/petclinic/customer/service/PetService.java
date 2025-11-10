package com.petclinic.customer.service;

import com.petclinic.customer.entity.Pet;
import com.petclinic.customer.entity.PetType;
import com.petclinic.customer.dto.PetDetails;
import com.petclinic.customer.dto.PetRequest;

import java.util.List;

public interface PetService {

    List<PetType> getAllPetTypes();

    Pet createPet(int ownerId, PetRequest petRequest);

    void updatePet(int petId, PetRequest petRequest);

    PetDetails getPetDetails(int petId);
}
