package tn.gestionprojets.backend.service;

import tn.gestionprojets.backend.dto.ProjetDetailleRequest;
import tn.gestionprojets.backend.entity.ProjetDetaille;

import java.util.List;

public interface IProjetDetailleService {
    ProjetDetaille addProjetDetaille(ProjetDetailleRequest request);
    ProjetDetaille updateProjetDetaille(ProjetDetailleRequest request);
    void deleteProjetDetaille(Long id);
    ProjetDetaille getProjetDetailleById(Long id);
    List<ProjetDetaille> getAllProjetsDetailles();
    List<ProjetDetaille> getProjetDetaillesByProjet(Long projetId);
    ProjetDetaille assignProjetDetailleToProjet(Long projetDetailleId, Long projetId);
}
