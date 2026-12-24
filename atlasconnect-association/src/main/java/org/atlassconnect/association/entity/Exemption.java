package org.atlassconnect.association.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.atlassconnect.association.enums.ExemptionStatus;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "exemption")
public class Exemption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "membership_id", nullable = false, unique = true)
    private Membership membership;

    @Column(nullable = false, length = 1000)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExemptionStatus status = ExemptionStatus.PENDING;

    @Column(name = "requested_at", nullable = false, updatable = false)
    private LocalDateTime requestedAt;

    @Column(name = "decided_at")
    private LocalDateTime decidedAt;

    @Column(name = "approved_by")
    private String approvedBy;

    public Exemption(Membership membership, String reason) {
        this.membership = Objects.requireNonNull(membership);

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException(
                    "Le motif de l'exemption est obligatoire."
            );
        }

        this.reason = reason.trim();
    }

    @PrePersist
    private void onCreate() {
        requestedAt = LocalDateTime.now();
    }
}