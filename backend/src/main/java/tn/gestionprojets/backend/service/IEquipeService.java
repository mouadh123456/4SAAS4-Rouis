package tn.gestionprojets.backend.service;

import tn.gestionprojets.backend.dto.EquipeRequest;
import tn.gestionprojets.backend.entity.Equipe;

import java.util.List;

public interface IEquipeService {
    Equipe addEquipe(EquipeRequest request);
    Equipe updateEquipe(EquipeRequest request);
    void deleteEquipe(Long id);
    Equipe getEquipeById(Long id);
    List<Equipe> getAllEquipes();
    List<Equipe> getEquipesByEntreprise(Long entrepriseId);
    Equipe assignEquipeToEntreprise(Long equipeId, Long entrepriseId);
    Equipe assignEquipeToProjet(Long equipeId, Long projetId);
}
