package com.fst.abs.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fst.abs.entities.Enseignant;
import com.fst.abs.repositories.EnseignantRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/enseignants")
public class EnseignantController {

    private final EnseignantRepository enseignantRepository;

    public EnseignantController(EnseignantRepository enseignantRepository) {
        this.enseignantRepository = enseignantRepository;
    }

    // 🔹 Récupérer tous les enseignants
    @GetMapping
    public List<Enseignant> getAll() {
        return enseignantRepository.findAll();
    }

    // 🔹 Ajouter un enseignant sans photo (JSON)
    @PostMapping
    public Enseignant create(@RequestBody Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    // 🔹 Ajouter un enseignant avec photo (multipart/form-data)
    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    public Enseignant uploadEnseignant(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("motDePasse") String motDePasse,
            @RequestParam(value = "photo", required = false) MultipartFile photo
    ) throws IOException {

        Enseignant e = new Enseignant();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setEmail(email);
        e.setMotDePasse(motDePasse);

        // Sauvegarde du fichier si présent
        if (photo != null && !photo.isEmpty()) {
            String uploadDir = "uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
            Path filePath = Paths.get(uploadDir, fileName);
            Files.write(filePath, photo.getBytes());
            e.setPhoto(fileName);
        }

        return enseignantRepository.save(e);
    }

    // 🔹 Mettre à jour un enseignant
    @PutMapping("/{id}")
    public Enseignant update(@PathVariable Long id, @RequestBody Enseignant e) {
        return enseignantRepository.findById(id).map(ens -> {
            ens.setNom(e.getNom());
            ens.setPrenom(e.getPrenom());
            ens.setEmail(e.getEmail());
            ens.setPhoto(e.getPhoto());
            ens.setMotDePasse(e.getMotDePasse());
            return enseignantRepository.save(ens);
        }).orElseThrow();
    }

    // 🔹 Supprimer un enseignant
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        enseignantRepository.deleteById(id);
    }
}
