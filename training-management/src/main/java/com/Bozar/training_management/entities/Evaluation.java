package com.Bozar.training_management.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Evaluation extends BaseEntity {

    private Double note;
    private String remarque;

    @ManyToOne
    private Stagiaire stagiaire;

    @ManyToOne
    private Formation formation;
}
