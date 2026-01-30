package com.Bozar.training_management.entities;

import com.Bozar.training_management.enums.StatutPresence;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Presence extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private StatutPresence  statut;

    @ManyToOne
    private Stagiaire stagiaire;

    @ManyToOne
    private Session session;
}
