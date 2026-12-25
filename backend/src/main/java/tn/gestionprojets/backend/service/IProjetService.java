package tn.gestionprojets.backend.service;

import tn.gestionprojets.backend.entity.Projet;

import java.util.List;

public interface IProjetService {
    Projet addProjet(Projet projet);
    Projet updateProjet(Projet projet);
    void deleteProjet(Long id);
    Projet getProjetById(Long id);
    List<Projet> getAllProjets();
}
