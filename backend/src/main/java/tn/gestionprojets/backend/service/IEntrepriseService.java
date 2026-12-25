package tn.gestionprojets.backend.service;

import tn.gestionprojets.backend.entity.Entreprise;

import java.util.List;

public interface IEntrepriseService {
    Entreprise addEntreprise(Entreprise entreprise);
    Entreprise updateEntreprise(Entreprise entreprise);
    void deleteEntreprise(Long id);
    Entreprise getEntrepriseById(Long id);
    List<Entreprise> getAllEntreprises();
}
