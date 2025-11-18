package com.ensa.tp2.pharm.dao;

import com.ensa.tp2.pharm.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
	Role findByNom(String nom);
}