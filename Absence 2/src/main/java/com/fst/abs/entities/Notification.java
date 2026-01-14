package com.fst.abs.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private String type; // INFO, WARNING, DANGER

    private LocalDateTime date;

    @ManyToOne
    private Etudiant etudiant;

    // Constructeurs
    public Notification() {}

    public Notification(String message, String type, Etudiant etudiant) {
        this.message = message;
        this.type = type;
        this.date = LocalDateTime.now();
        this.etudiant = etudiant;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public Etudiant getEtudiant() {
		return etudiant;
	}

	public void setEtudiant(Etudiant etudiant) {
		this.etudiant = etudiant;
	}

    
}
