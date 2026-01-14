package com.fst.abs.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fst.abs.entities.Enseignant;


@Repository
public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

}