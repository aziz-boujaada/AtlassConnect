package org.atlassconnect.association.dto.response;

import java.time.LocalDateTime;

public record VillageResponse(
        Long id,
        String name,
        String commune,
        String province,
        Integer population,
        LocalDateTime createdAt,
        Long associationId
) {}
