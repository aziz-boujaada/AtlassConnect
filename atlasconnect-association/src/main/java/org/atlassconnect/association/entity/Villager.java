package org.atlassconnect.association.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.atlassconnect.association.enums.ResidenceType;
import org.atlassconnect.association.enums.VillagerStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "villager")
public class Villager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "keycloak_user_id", nullable = false, unique = true)
    private String keycloakUserId;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    private String phone;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "residence_type", nullable = false)
    private ResidenceType residenceType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VillagerStatus status = VillagerStatus.ACTIVE;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "village_id", nullable = false)
    private Village village;

    public Villager(String keycloakUserId, String firstName, String lastName,
                    String phone, LocalDate birthDate,
                    ResidenceType residenceType, Village village) {
        this.keycloakUserId = keycloakUserId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.birthDate = birthDate;
        this.residenceType = residenceType;
        this.village = village;
    }

    @PrePersist
    private void onCreate() {
        createdAt = LocalDateTime.now();
    }
}