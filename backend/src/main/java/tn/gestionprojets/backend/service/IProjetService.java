package tn.gestionprojets.backend.service;

import tn.gestionprojets.backend.dto.ProjetRequest;
import tn.gestionprojets.backend.entity.Projet;

import java.util.List;

public interface IProjetService {
    Projet addProjet(ProjetRequest request);
    Projet updateProjet(ProjetRequest request);
    void deleteProjet(Long id);
    Projet getProjetById(Long id);
    List<Projet> getAllProjets();
}
