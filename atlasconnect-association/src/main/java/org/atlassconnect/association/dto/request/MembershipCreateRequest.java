package org.atlassconnect.association.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record MembershipCreateRequest(
        @NotNull(message = "Le villageois est obligatoire.")
        @Positive
        Long villagerId,

        @NotNull(message = "L'association est obligatoire.")
        @Positive
        Long associationId,

        @NotNull(message = "La date de début est obligatoire.")
        @PastOrPresent(message = "La date de début ne peut pas être dans le futur.")
        LocalDate startDate
) {}
