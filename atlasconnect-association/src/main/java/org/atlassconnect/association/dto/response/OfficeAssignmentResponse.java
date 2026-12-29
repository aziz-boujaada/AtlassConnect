package org.atlassconnect.association.dto.response;

import org.atlassconnect.association.enums.OfficePosition;

import java.time.LocalDate;

public record OfficeAssignmentResponse(
        Long id,
        OfficePosition position,
        LocalDate startDate,
        LocalDate endDate,
        Long associationId,
        Long villagerId
) {}
