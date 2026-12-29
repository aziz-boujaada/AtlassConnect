package org.atlassconnect.association.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.atlassconnect.association.enums.ResidenceType;

import java.time.LocalDate;

public record VillagerCreateRequest(
        @NotBlank(message = "L'identifiant Keycloak est obligatoire.")
        @Size(max = 255)
        String keycloakUserId,

        @NotBlank(message = "Le prénom est obligatoire.")
        @Size(max = 255)
        String firstName,

        @NotBlank(message = "Le nom est obligatoire.")
        @Size(max = 255)
        String lastName,

        @Size(max = 255)
        String phone,

        @Past(message = "La date de naissance doit être dans le passé.")
        LocalDate birthDate,

        @NotNull(message = "Le type de résidence est obligatoire.")
        ResidenceType residenceType,

        @NotNull(message = "Le village est obligatoire.")
        @Positive
        Long villageId
) {}
