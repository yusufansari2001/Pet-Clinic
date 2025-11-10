package com.petclinic.customer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Date;

/**
 * DTO for Pet creation and update requests.
 */
public record PetRequest(
        int id,
        @NotNull
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate birthDate,
        @NotNull
        @Size(min = 1, message = "Pet name must not be empty")
        String name,
        @NotNull(message = "Type ID is required")
        int typeId
) {
}
