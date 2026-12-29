package org.atlassconnect.association.dto.response;

import org.atlassconnect.association.enums.ExemptionStatus;

import java.time.LocalDateTime;

public record ExemptionResponse(
        Long id,
        Long membershipId,
        String reason,
        ExemptionStatus status,
        LocalDateTime requestedAt,
        LocalDateTime decidedAt,
        String approvedBy
) {}
