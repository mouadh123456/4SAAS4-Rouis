package tn.gestionprojets.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.gestionprojets.backend.dto.ProjetRequest;
import tn.gestionprojets.backend.entity.Projet;
import tn.gestionprojets.backend.exception.RessourceIntrouvableException;
import tn.gestionprojets.backend.repository.ProjetRepository;
import tn.gestionprojets.backend.service.IProjetService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    ProjetRepository projetRepository;

    @Override
    public Projet addProjet(ProjetRequest request) {
        return enregistrer(new Projet(), request);
    }

    @Override
    public Projet updateProjet(ProjetRequest request) {
        Projet projet = Optional.ofNullable(request.id())
                .flatMap(projetRepository::findById)
                .orElseThrow(() -> new RessourceIntrouvableException("Projet", request.id()));
        return enregistrer(projet, request);
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }

    @Override
    public Projet getProjetById(Long id) {
        return projetRepository.findById(id).orElse(null);
    }

    @Override
    public List<Projet> getAllProjets() {
        return projetRepository.findAll();
    }

    /** Copie seulement les champs autorises, les autres relations restent intactes. */
    private Projet enregistrer(Projet projet, ProjetRequest request) {
        projet.setSujet(request.sujet());
        return projetRepository.save(projet);
    }
}
