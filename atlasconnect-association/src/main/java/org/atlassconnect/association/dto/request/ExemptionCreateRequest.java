package org.atlassconnect.association.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ExemptionCreateRequest(
        @NotNull(message = "La cotisation est obligatoire.")
        @Positive
        Long membershipId,

        @NotBlank(message = "Le motif est obligatoire.")
        @Size(max = 1000)
        String reason
) {}
