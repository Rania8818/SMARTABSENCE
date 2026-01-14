package com.fst.abs.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.*;

@Entity
public class AbsEtud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String raison;

    @ManyToOne
    @JoinColumn(name = "id_Etudiant")
    @JsonIdentityInfo(
            generator = ObjectIdGenerators.PropertyGenerator.class,
            property = "id"
        )
        @JsonIdentityReference(alwaysAsId = true)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "id_Classe")
    @JsonIdentityInfo(
            generator = ObjectIdGenerators.PropertyGenerator.class,
            property = "id"
        )
        @JsonIdentityReference(alwaysAsId = true)
    private Classe classe;

    public AbsEtud() {}

    public AbsEtud(LocalDate date, String raison, Etudiant etudiant, Classe classe) {
        this.date = date;
        this.raison = raison;
        this.etudiant = etudiant;
        this.classe = classe;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getRaison() { return raison; }
    public void setRaison(String raison) { this.raison = raison; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Classe getClasse() { return classe; }
    public void setClasse(Classe classe) { this.classe = classe; }
}
