package com.ensa.tp2.pharm.service;

import com.ensa.tp2.pharm.model.Medicament;
import java.util.List;
import java.util.Optional;

public interface ProduitServiceInterface {
    List<Medicament> getAllProduits();
    Optional<Medicament> getProduitById(Long id);
    Medicament saveProduit(Medicament medicament);
    Medicament updateProduit(Long id, Medicament produitDetails);
    void deleteProduit(Long id);
}
