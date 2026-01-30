package com.Bozar.training_management.entities;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Salle extends BaseEntity {

    private String nom;
    private int capacite;
}