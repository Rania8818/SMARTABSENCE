package com.fst.abs.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fst.abs.entities.AbsEtud;
@Repository
public interface AbsEtudRepository extends JpaRepository<AbsEtud, Long>{

}
