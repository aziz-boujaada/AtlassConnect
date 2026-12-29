package org.atlassconnect.association.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SubscriptionPaymentCreateRequest(
        @NotNull(message = "La cotisation est obligatoire.")
        @Positive
        Long membershipId,

        @NotNull(message = "Le montant est obligatoire.")
        @Positive
        BigDecimal amount,

        @NotNull(message = "La date de paiement est obligatoire.")
        @PastOrPresent(message = "La date de paiement ne peut pas être dans le futur.")
        LocalDateTime paidAt,

        @NotBlank(message = "Le numéro de reçu est obligatoire.")
        @Size(max = 255)
        String receiptNumber,

        @NotBlank(message = "Le validateur est obligatoire.")
        @Size(max = 255)
        String validatedBy
) {}
