package com.fst.abs.controllers;
import java.util.List;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.web.bind.annotation.*;

import com.fst.abs.repositories.AbsEnseignRepository;
import com.fst.abs.entities.AbsEnseign;
import com.fst.abs.entities.AbsEtud;
import com.fst.abs.entities.Enseignant;

@RestController
@RequestMapping("/absenseign")
@CrossOrigin(origins = "*") 
public class AbsEnseignController {
	private final AbsEnseignRepository repository;

    public AbsEnseignController(AbsEnseignRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AbsEnseign> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public AbsEnseign create(@RequestBody AbsEnseign abs) {
        return repository.save(abs);
    }

    @PutMapping("/{id}")
    public AbsEnseign update(@PathVariable Long id, @RequestBody AbsEnseign a) {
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

