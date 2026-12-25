package tn.gestionprojets.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.gestionprojets.backend.dto.ProjetDetailleRequest;
import tn.gestionprojets.backend.entity.Projet;
import tn.gestionprojets.backend.entity.ProjetDetaille;
import tn.gestionprojets.backend.exception.RessourceIntrouvableException;
import tn.gestionprojets.backend.repository.ProjetDetailleRepository;
import tn.gestionprojets.backend.repository.ProjetRepository;
import tn.gestionprojets.backend.service.IProjetDetailleService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    ProjetDetailleRepository projetDetailleRepository;
    ProjetRepository projetRepository;

    @Override
    public ProjetDetaille addProjetDetaille(ProjetDetailleRequest request) {
        return enregistrer(new ProjetDetaille(), request);
    }

    @Override
    public ProjetDetaille updateProjetDetaille(ProjetDetailleRequest request) {
        ProjetDetaille projetDetaille = Optional.ofNullable(request.id())
                .flatMap(projetDetailleRepository::findById)
                .orElseThrow(() -> new RessourceIntrouvableException("ProjetDetaille", request.id()));
        return enregistrer(projetDetaille, request);
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }

    @Override
    public ProjetDetaille getProjetDetailleById(Long id) {
        return projetDetailleRepository.findById(id).orElse(null);
    }

    @Override
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleRepository.findAll();
    }

    @Override
    public List<ProjetDetaille> getProjetDetaillesByProjet(Long projetId) {
        return projetDetailleRepository.findByProjetId(projetId);
    }

    @Override
    public ProjetDetaille assignProjetDetailleToProjet(Long projetDetailleId, Long projetId) {
        ProjetDetaille projetDetaille = projetDetailleRepository.findById(projetDetailleId).orElse(null);
        Projet projet = projetRepository.findById(projetId).orElse(null);
        projetDetaille.setProjet(projet);
        return projetDetailleRepository.save(projetDetaille);
    }

    /** Copie seulement les champs autorises, les autres relations restent intactes. */
    private ProjetDetaille enregistrer(ProjetDetaille projetDetaille, ProjetDetailleRequest request) {
        projetDetaille.setDescription(request.description());
        projetDetaille.setTechnologie(request.technologie());
        projetDetaille.setCoutProvisoire(request.coutProvisoire());
        projetDetaille.setDateDebut(request.dateDebut());
        projetDetaille.setProjet(request.projet() == null ? null : trouverProjet(request.projet().id()));
        return projetDetailleRepository.save(projetDetaille);
    }

    private Projet trouverProjet(Long id) {
        return Optional.ofNullable(id)
                .flatMap(projetRepository::findById)
                .orElseThrow(() -> new RessourceIntrouvableException("Projet", id));
    }
}
