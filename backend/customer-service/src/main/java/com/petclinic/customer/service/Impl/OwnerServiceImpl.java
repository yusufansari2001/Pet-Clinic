package com.petclinic.customer.service.Impl;

import com.petclinic.customer.dto.OwnerRequest;
import com.petclinic.customer.exception.ResourceNotFoundException;
import com.petclinic.customer.entity.Owner;
import com.petclinic.customer.repository.OwnerRepository;
import com.petclinic.customer.service.OwnerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerServiceImpl(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @Override
    public Owner createOwner(OwnerRequest ownerRequest) {
        Owner owner = new Owner();
        owner.setFirstName(ownerRequest.firstName());
        owner.setLastName(ownerRequest.lastName());
        owner.setAddress(ownerRequest.address());
        owner.setCity(ownerRequest.city());
        owner.setTelephone(ownerRequest.telephone());
        return ownerRepository.save(owner);
    }

    @Override
    public Optional<Owner> getOwnerById(Integer ownerId) {
        return ownerRepository.findById(ownerId);
    }

    @Override
    public List<Owner> getAllOwners() {
        return ownerRepository.findAll();
    }

    @Override
    public void updateOwner(Integer ownerId, OwnerRequest ownerRequest) {
        Owner existingOwner = ownerRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner with ID " + ownerId + " not found"));

        existingOwner.setFirstName(ownerRequest.firstName());
        existingOwner.setLastName(ownerRequest.lastName());
        existingOwner.setAddress(ownerRequest.address());
        existingOwner.setCity(ownerRequest.city());
        existingOwner.setTelephone(ownerRequest.telephone());

        ownerRepository.save(existingOwner);
    }
}
