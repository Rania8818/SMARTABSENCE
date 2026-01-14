package com.fst.abs.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fst.abs.entities.Classe;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {



}
