package com.petclinic.customer.repository;

import com.petclinic.customer.entity.Pet;
import com.petclinic.customer.entity.PetType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PetRepository extends JpaRepository<Pet, Integer> {

    /**
     * Retrieves all pet types from the database.
     */
    @Query("SELECT p FROM PetType p ORDER BY p.name")
    List<PetType> findAllPetTypes();

    /**
     * Finds a specific PetType by ID.
     */
    @Query("SELECT p FROM PetType p WHERE p.id = :typeId")
    Optional<PetType> findPetTypeById(@Param("typeId") Integer typeId);
}
