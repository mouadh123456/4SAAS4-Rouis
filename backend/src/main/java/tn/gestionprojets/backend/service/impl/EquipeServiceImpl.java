package tn.gestionprojets.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.gestionprojets.backend.dto.EquipeRequest;
import tn.gestionprojets.backend.entity.Entreprise;
import tn.gestionprojets.backend.entity.Equipe;
import tn.gestionprojets.backend.entity.Projet;
import tn.gestionprojets.backend.exception.RessourceIntrouvableException;
import tn.gestionprojets.backend.repository.EntrepriseRepository;
import tn.gestionprojets.backend.repository.EquipeRepository;
import tn.gestionprojets.backend.repository.ProjetRepository;
import tn.gestionprojets.backend.service.IEquipeService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    EquipeRepository equipeRepository;
    EntrepriseRepository entrepriseRepository;
    ProjetRepository projetRepository;

    @Override
    public Equipe addEquipe(EquipeRequest request) {
        return enregistrer(new Equipe(), request);
    }

    @Override
    public Equipe updateEquipe(EquipeRequest request) {
        Equipe equipe = Optional.ofNullable(request.id())
                .flatMap(equipeRepository::findById)
                .orElseThrow(() -> new RessourceIntrouvableException("Equipe", request.id()));
        return enregistrer(equipe, request);
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

    @Override
    public Equipe getEquipeById(Long id) {
        return equipeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Equipe> getAllEquipes() {
        return equipeRepository.findAll();
    }

    @Override
    public List<Equipe> getEquipesByEntreprise(Long entrepriseId) {
        return equipeRepository.findByEntrepriseId(entrepriseId);
    }

    @Override
    public Equipe assignEquipeToEntreprise(Long equipeId, Long entrepriseId) {
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId).orElse(null);
        equipe.setEntreprise(entreprise);
        return equipeRepository.save(equipe);
    }

    @Override
    public Equipe assignEquipeToProjet(Long equipeId, Long projetId) {
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);
        Projet projet = projetRepository.findById(projetId).orElse(null);
        equipe.getProjets().add(projet);
        return equipeRepository.save(equipe);
    }

    /** Copie seulement les champs autorises, les autres relations restent intactes. */
    private Equipe enregistrer(Equipe equipe, EquipeRequest request) {
        equipe.setNom(request.nom());
        equipe.setSpecialite(request.specialite());
        equipe.setEntreprise(request.entreprise() == null ? null : trouverEntreprise(request.entreprise().id()));
        return equipeRepository.save(equipe);
    }

    private Entreprise trouverEntreprise(Long id) {
        return Optional.ofNullable(id)
                .flatMap(entrepriseRepository::findById)
                .orElseThrow(() -> new RessourceIntrouvableException("Entreprise", id));
    }
}
