package com.fst.abs.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fst.abs.entities.Etudiant;
import com.fst.abs.repositories.EtudiantRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/etudiants")

public class EtudiantController {

    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository etudiantRepository) {
        this.repository = etudiantRepository;
    }

    @GetMapping
    public List<Etudiant> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Etudiant create(@RequestBody Etudiant e) {
        return repository.save(e);
    }

    // ✅ Nouvelle méthode pour upload de photo
    @PostMapping(
    	    value = "/upload",
    	    consumes = {"multipart/form-data"}
    	)
    public Etudiant uploadEtudiant(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("motDePasse") String motDePasse,
            @RequestParam(value = "photo", required = false) MultipartFile photo
    ) throws IOException {

        Etudiant e = new Etudiant();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setEmail(email);
        e.setMotDePasse(motDePasse);

        if (photo != null && !photo.isEmpty()) {
            String uploadDir = "uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
            Path filePath = Paths.get(uploadDir, fileName);
            Files.write(filePath, photo.getBytes());
            e.setPhoto(fileName);
        }

        return repository.save(e);
    }

    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e) {
        return repository.findById(id).map(etud -> {
            etud.setNom(e.getNom());
            etud.setPrenom(e.getPrenom());
            etud.setEmail(e.getEmail());
            etud.setPhoto(e.getPhoto());
            etud.setMotDePasse(e.getMotDePasse());
            return repository.save(etud);
        }).orElseThrow();
    }
    @GetMapping("/{id}/notifications")
    public String getNotifications(@PathVariable Long id) {
        Etudiant etudiant = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));
        
        // ✅ Si éliminé, retourner message simple
        if (etudiant.isElimine()) {
            return "Vous avez dépassé la limite des absences. Total absences: " + etudiant.getAbsences();
        }
        
        // ✅ Sinon, retourner les absences actuelles
        return "Nombre d'absences: " + etudiant.getAbsences();
    }
    @PutMapping("/{id}/absence")
    public Etudiant ajouterAbsence(@PathVariable Long id) {
        return repository.findById(id).map(etud -> {
            etud.ajouterAbsence();   // Appel de la méthode de l'entité
            return repository.save(etud);
        }).orElseThrow();
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
       repository.deleteById(id);
    }
}
