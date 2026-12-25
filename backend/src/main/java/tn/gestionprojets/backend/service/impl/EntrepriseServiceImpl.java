package tn.gestionprojets.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.gestionprojets.backend.dto.EntrepriseRequest;
import tn.gestionprojets.backend.entity.Entreprise;
import tn.gestionprojets.backend.exception.RessourceIntrouvableException;
import tn.gestionprojets.backend.repository.EntrepriseRepository;
import tn.gestionprojets.backend.service.IEntrepriseService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {

    EntrepriseRepository entrepriseRepository;

    @Override
    public Entreprise addEntreprise(EntrepriseRequest request) {
        return enregistrer(new Entreprise(), request);
    }

    @Override
    public Entreprise updateEntreprise(EntrepriseRequest request) {
        Entreprise entreprise = Optional.ofNullable(request.id())
                .flatMap(entrepriseRepository::findById)
                .orElseThrow(() -> new RessourceIntrouvableException("Entreprise", request.id()));
        return enregistrer(entreprise, request);
    }

    @Override
    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    @Override
    public Entreprise getEntrepriseById(Long id) {
        return entrepriseRepository.findById(id).orElse(null);
    }

    @Override
    public List<Entreprise> getAllEntreprises() {
        return entrepriseRepository.findAll();
    }

    /** Copie seulement les champs autorises, les autres relations restent intactes. */
    private Entreprise enregistrer(Entreprise entreprise, EntrepriseRequest request) {
        entreprise.setNom(request.nom());
        entreprise.setAdresse(request.adresse());
        return entrepriseRepository.save(entreprise);
    }
}
