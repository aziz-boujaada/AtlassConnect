package org.atlassconnect.association.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "subscription_payment")
public class SubscriptionPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "membership_id", nullable = false, unique = true)
    private Membership membership;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "paid_at", nullable = false)
    private LocalDateTime paidAt;

    @Column(name = "receipt_number", nullable = false)
    private String receiptNumber;

    @Column(name = "validated_by", nullable = false)
    private String validatedBy;

    public SubscriptionPayment(Membership membership, BigDecimal amount,
                               LocalDateTime paidAt, String receiptNumber,
                               String validatedBy) {
        this.membership = Objects.requireNonNull(membership);
        this.amount = Objects.requireNonNull(amount);
        this.paidAt = Objects.requireNonNull(paidAt);
        this.receiptNumber = Objects.requireNonNull(receiptNumber);
        this.validatedBy = Objects.requireNonNull(validatedBy);

        if (amount.compareTo(membership.getAnnualFee()) != 0) {
            throw new IllegalArgumentException(
                    "Le paiement doit couvrir la totalite de la cotisation."
            );
        }
    }
}