package org.atlassconnect.association.dto.response;

import org.atlassconnect.association.enums.ResidenceType;
import org.atlassconnect.association.enums.VillagerStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record VillagerResponse(
        Long id,
        String keycloakUserId,
        String firstName,
        String lastName,
        String phone,
        LocalDate birthDate,
        ResidenceType residenceType,
        VillagerStatus status,
        LocalDateTime createdAt,
        Long villageId
) {}
