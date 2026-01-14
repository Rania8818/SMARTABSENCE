package com.fst.abs.controllers;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.fst.abs.repositories.AbsEtudRepository;
import com.fst.abs.repositories.EtudiantRepository;
import com.fst.abs.entities.AbsEtud;
import com.fst.abs.entities.Etudiant;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/absetud")
public class AbsEtudController {

    private final AbsEtudRepository repository;
    private final EtudiantRepository etudiantRepository;

    public AbsEtudController(AbsEtudRepository repository,
                             EtudiantRepository etudiantRepository) {
        this.repository = repository;
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping
    public List<AbsEtud> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public AbsEtud create(@RequestBody AbsEtud abs) {
    	if (abs.getEtudiant() == null) {
    	    throw new RuntimeException("L'étudiant est obligatoire.");
    	}

        // Récupérer l'étudiant lié à l'absence
        Etudiant etud = abs.getEtudiant();

        if (etud == null || etud.getId() == null) {
            throw new RuntimeException("L'étudiant est obligatoire.");
        }

        // Charger l'étudiant depuis la BD
        Etudiant etudiantBD = etudiantRepository.findById(etud.getId())
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));

        // Incrémenter absences
        etudiantBD.ajouterAbsence();

        // Sauvegarder l'étudiant mis à jour
        etudiantRepository.save(etudiantBD);

        // Sauvegarder l'absence
        abs.setEtudiant(etudiantBD);

        return repository.save(abs);
    }

    @PutMapping("/{id}")
    public AbsEtud update(@PathVariable Long id, @RequestBody AbsEtud a) {
        return repository.findById(id).map(abs -> {
            abs.setDate(a.getDate());
            abs.setRaison(a.getRaison());
            return repository.save(abs);
        }).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
