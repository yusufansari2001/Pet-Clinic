package com.petclinic.customer.controller;

import com.petclinic.customer.dto.OwnerRequest;
import com.petclinic.customer.entity.Owner;
import com.petclinic.customer.exception.ResourceNotFoundException;
import com.petclinic.customer.service.OwnerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Owner operations.
 * Handles CRUD operations for the Owner entity.
 */
@RestController
@RequestMapping("/api/owners")
@CrossOrigin(origins = "http://localhost:3000") // optional if using React frontend
public class OwnerController {

    private static final Logger log = LoggerFactory.getLogger(OwnerController.class);

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    /**
     * Create a new Owner.
     */
    @PostMapping
    public ResponseEntity<Owner> createOwner(@Valid @RequestBody OwnerRequest ownerRequest) {
        log.debug("Received request to create owner: {}", ownerRequest);
        Owner createdOwner = ownerService.createOwner(ownerRequest);
        log.info("Created new owner with ID {}", createdOwner.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOwner);
    }

    /**
     * Get a specific Owner by ID.
     */
    @GetMapping("/{ownerId}")
    public ResponseEntity<Owner> getOwnerById(@PathVariable @Min(1) Integer ownerId) {
        Owner owner = ownerService.getOwnerById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner with ID " + ownerId + " not found"));
        return ResponseEntity.ok(owner);
    }

    /**
     * Get all Owners.
     */
    @GetMapping
    public ResponseEntity<List<Owner>> getAllOwners() {
        List<Owner> owners = ownerService.getAllOwners();
        return ResponseEntity.ok(owners);
    }

    /**
     * Update an existing Owner.
     */
    @PutMapping("/{ownerId}")
    public ResponseEntity<Void> updateOwner(
            @PathVariable @Min(1) Integer ownerId,
            @Valid @RequestBody OwnerRequest ownerRequest
    ) {
        log.debug("Received request to update owner with ID {}: {}", ownerId, ownerRequest);
        ownerService.updateOwner(ownerId, ownerRequest);
        log.info("Updated owner with ID {}", ownerId);
        return ResponseEntity.noContent().build();
    }
}
