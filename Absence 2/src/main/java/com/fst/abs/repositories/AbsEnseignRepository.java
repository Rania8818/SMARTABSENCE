package com.fst.abs.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fst.abs.entities.AbsEnseign;

@Repository
public interface AbsEnseignRepository  extends JpaRepository <AbsEnseign, Long>{

}
