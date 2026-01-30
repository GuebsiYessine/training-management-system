package com.Bozar.training_management.entities;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Setter;
import lombok.Getter;

@Entity
@Getter
@Setter
public class Session extends BaseEntity {

    private Date date;

    @ManyToOne
    private Formation formation;

    @ManyToOne
    private Formateur formateur;
}
