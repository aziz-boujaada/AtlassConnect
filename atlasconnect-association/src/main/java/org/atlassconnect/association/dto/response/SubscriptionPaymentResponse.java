package org.atlassconnect.association.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SubscriptionPaymentResponse(
        Long id,
        Long membershipId,
        BigDecimal amount,
        LocalDateTime paidAt,
        String receiptNumber,
        String validatedBy
) {}
