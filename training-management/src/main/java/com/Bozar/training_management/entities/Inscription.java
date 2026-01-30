package com.Bozar.training_management.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

@Entity
@Getter
@Setter
public class Inscription extends BaseEntity {

    private Date dateInscription;

    @ManyToOne
    private Stagiaire stagiaire;

    @ManyToOne
    private Formation formation;
}
