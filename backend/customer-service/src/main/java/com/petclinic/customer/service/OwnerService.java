package com.petclinic.customer.service;

import com.petclinic.customer.dto.OwnerRequest;
import com.petclinic.customer.entity.Owner;

import java.util.List;
import java.util.Optional;

public interface OwnerService {
    Owner createOwner(OwnerRequest ownerRequest);
    Optional<Owner> getOwnerById(Integer ownerId);
    List<Owner> getAllOwners();
    void updateOwner(Integer ownerId, OwnerRequest ownerRequest);
}
