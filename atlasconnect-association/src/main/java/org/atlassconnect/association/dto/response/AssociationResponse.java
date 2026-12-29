package org.atlassconnect.association.dto.response;

import org.atlassconnect.association.enums.AssociationStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AssociationResponse(
        Long id,
        String name,
        String registrationNumber,
        String address,
        LocalDate foundationDate,
        AssociationStatus status,
        LocalDateTime verifiedAt,
        String verifiedBy
) {}