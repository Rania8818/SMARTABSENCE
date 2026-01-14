package com.fst.abs.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nom;

    private String prenom;
    private String email;
    private String photo;
    private String motDePasse;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore  // ✅ Empêche l'affichage des notifications dans la réponse
    private List<Notification> notifications = new ArrayList<>();


    // --- GETTERS & SETTERS ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    private int absences = 0;
    private boolean elimine = false;

    // Getters et setters

    public int getAbsences() { return absences; }
    public void setAbsences(int absences) { this.absences = absences; }

    public boolean isElimine() { return elimine; }
    public void setElimine(boolean elimine) { this.elimine = elimine; }
    
    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }
    // Méthode métier : ajouter une absence
   public void ajouterAbsence() {
        this.absences++;

        Notification notif1 = new Notification(
            "Une absence a été enregistrée. Total : " + this.absences,
            "INFO",
            this
        );
        this.notifications.add(notif1);

        if (this.absences > 3) {
            this.elimine = true;
            Notification notif2 = new Notification(
                "⚠️ Seuil d'absences dépassé. Vous êtes éliminé.",
                "DANGER",
                this
            );
            this.notifications.add(notif2);
        }
    }


    // --- CONSTRUCTEURS ---
    public Etudiant(String nom, String prenom, String email, String photo, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
       	this.photo = photo;
        this.motDePasse = motDePasse;
    }

    public Etudiant() {
    }
}
