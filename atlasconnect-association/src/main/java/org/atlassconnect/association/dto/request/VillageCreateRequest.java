package org.atlassconnect.association.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record VillageCreateRequest(
        @NotBlank(message = "Le nom du village est obligatoire.")
        @Size(max = 255)
        String name,

        @NotBlank(message = "La commune est obligatoire.")
        @Size(max = 255)
        String commune,

        @NotBlank(message = "La province est obligatoire.")
        @Size(max = 255)
        String province,

        @PositiveOrZero(message = "La population ne peut pas être négative.")
        Integer population,

        @NotNull(message = "L'association est obligatoire.")
        @Positive
        Long associationId
) {}
