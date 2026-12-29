package org.atlassconnect.association.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record AssociationCreateRequest(

        @NotBlank(message = "Le nom de l'association est obligatoire.")
        @Size(max = 255)
        String name,

        @NotBlank(message = "Le numéro d'enregistrement est obligatoire.")
        @Size(max = 255)
        String registrationNumber,

        @Size(max = 255)
        String address,

        @PastOrPresent(message = "La date de fondation ne peut pas être dans le futur.")
        LocalDate foundationDate
) {}