package org.atlassconnect.association.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.atlassconnect.association.enums.AssociationStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "association")
public class Association {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "registration_number", nullable = false, unique = true)
    private String registrationNumber;

    private String address;

    @Column(name = "foundation_date")
    private LocalDate foundationDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssociationStatus status = AssociationStatus.PENDING_VERIFICATION;

    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    @Column(name = "verified_by")
    private String verifiedBy;

    public Association(String name, String registrationNumber,
                       String address, LocalDate foundationDate) {
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.address = address;
        this.foundationDate = foundationDate;
    }
}