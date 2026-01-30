package com.Bozar.training_management.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Formation extends BaseEntity {

    @NotBlank
    private String titre;

    private String description;

    private Date dateDebut;
    private Date dateFin;

    @OneToMany(mappedBy = "formation")
    private List<Session> sessions;
}

