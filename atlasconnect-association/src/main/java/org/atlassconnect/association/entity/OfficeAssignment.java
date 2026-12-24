package org.atlassconnect.association.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.atlassconnect.association.enums.OfficePosition;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "office_assignment")
public class OfficeAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OfficePosition position;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "association_id", nullable = false)
    private Association association;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "villager_id", nullable = false)
    private Villager villager;

    public OfficeAssignment(Association association, Villager villager,
                            OfficePosition position, LocalDate startDate) {
        this.association = Objects.requireNonNull(association);
        this.villager = Objects.requireNonNull(villager);
        this.position = Objects.requireNonNull(position);
        this.startDate = Objects.requireNonNull(startDate);
    }

    public boolean isActiveOn(LocalDate date) {
        return !date.isBefore(startDate)
                && (endDate == null || !date.isAfter(endDate));
    }

    public boolean isActive() {
        return isActiveOn(LocalDate.now());
    }
}