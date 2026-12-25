package tn.gestionprojets.backend.service;

import tn.gestionprojets.backend.dto.EntrepriseRequest;
import tn.gestionprojets.backend.entity.Entreprise;

import java.util.List;

public interface IEntrepriseService {
    Entreprise addEntreprise(EntrepriseRequest request);
    Entreprise updateEntreprise(EntrepriseRequest request);
    void deleteEntreprise(Long id);
    Entreprise getEntrepriseById(Long id);
    List<Entreprise> getAllEntreprises();
}
