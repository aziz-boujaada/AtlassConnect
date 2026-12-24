package org.atlassconnect.association.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "village")
public class Village {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String commune;

    @Column(nullable = false)
    private String province;

    private Integer population;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "association_id", nullable = false, unique = true)
    private Association association;

    public Village(String name, String commune, String province,
                   Integer population,
                   Association association) {
        this.name = name;
        this.commune = commune;
        this.province = province;
        this.population = population;
        this.association = association;
    }

    @PrePersist
    private void onCreate() {
        createdAt = LocalDateTime.now();
    }
}