package com.Bozar.training_management.entities;



import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Stagiaire extends Utilisateur {

    @NotBlank
    private String niveau;

    private String telephone;
}

