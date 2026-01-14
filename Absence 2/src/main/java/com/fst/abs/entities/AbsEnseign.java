package com.fst.abs.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.*;

@Entity
public class AbsEnseign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String raison;

    @ManyToOne
    @JoinColumn(name = "id_Enseignant")
    @JsonIdentityInfo(
            generator = ObjectIdGenerators.PropertyGenerator.class,
            property = "id"
        )
        @JsonIdentityReference(alwaysAsId = true)
    private Enseignant enseignant;

    @ManyToOne
    @JoinColumn(name = "id_Classe")
    @JsonIdentityInfo(
            generator = ObjectIdGenerators.PropertyGenerator.class,
            property = "id"
        )
        @JsonIdentityReference(alwaysAsId = true)
    private Classe classe;

    public AbsEnseign() {}

    public AbsEnseign(LocalDate date, String raison, Enseignant enseignant, Classe classe) {
        this.date = date;
        this.raison = raison;
        this.enseignant = enseignant;
        this.classe = classe;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getRaison() { return raison; }
    public void setRaison(String raison) { this.raison = raison; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }

    public Classe getClasse() { return classe; }
    public void setClasse(Classe classe) { this.classe = classe; }
}
