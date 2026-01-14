package com.fst.abs.controllers;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.fst.abs.entities.Classe;
import com.fst.abs.entities.Enseignant;
import com.fst.abs.repositories.ClasseRepository;
import com.fst.abs.repositories.EnseignantRepository;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/classes")

public class ClasseController {

    private final ClasseRepository classeRepository;
    private final EnseignantRepository enseignantRepository;

    public ClasseController(ClasseRepository classeRepository, EnseignantRepository enseignantRepository) {
        this.classeRepository = classeRepository;
        this.enseignantRepository = enseignantRepository;
    }

    @GetMapping
    public List<Classe> getAll() {
        return classeRepository.findAll();
    }

    // ✅ Créer une classe avec un enseignant affecté
    @PostMapping
    public Classe create(@RequestBody Classe c) {
        if (c.getEnseignant() != null && c.getEnseignant().getId() != null) {
            Enseignant e = enseignantRepository.findById(c.getEnseignant().getId())
                    .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));
            c.setEnseignant(e);
        }
        return classeRepository.save(c);
    }

    // ✅ Modifier une classe (et éventuellement changer l'enseignant)
    @PutMapping("/{id}")
    public Classe update(@PathVariable Long id, @RequestBody Classe c) {
        return classeRepository.findById(id).map(classe -> {
            classe.setNom(c.getNom());
            if (c.getEnseignant() != null && c.getEnseignant().getId() != null) {
                Enseignant e = enseignantRepository.findById(c.getEnseignant().getId())
                        .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));
                classe.setEnseignant(e);
            }
            return classeRepository.save(classe);
        }).orElseThrow(() -> new RuntimeException("Classe introuvable"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        classeRepository.deleteById(id);
    }
}
