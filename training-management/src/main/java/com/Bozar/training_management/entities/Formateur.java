package com.Bozar.training_management.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "formateurs")

@Getter 
@Setter
@NoArgsConstructor

public class Formateur extends Utilisateur {
	@NotBlank
    private String specialite;

}
