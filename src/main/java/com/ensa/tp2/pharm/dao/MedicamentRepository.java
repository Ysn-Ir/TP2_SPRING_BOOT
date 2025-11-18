package com.ensa.tp2.pharm.dao;

import com.ensa.tp2.pharm.model.Medicament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicamentRepository extends JpaRepository<Medicament, Long> {
}