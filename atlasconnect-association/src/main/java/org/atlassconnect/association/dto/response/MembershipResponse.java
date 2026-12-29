package org.atlassconnect.association.dto.response;

import org.atlassconnect.association.enums.MembershipStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record MembershipResponse(
        Long id,
        Long villagerId,
        Long associationId,
        LocalDate startDate,
        LocalDate expirationDate,
        BigDecimal annualFee,
        MembershipStatus status,
        LocalDateTime createdAt
) {}
