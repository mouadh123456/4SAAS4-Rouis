package tn.gestionprojets.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.gestionprojets.backend.entity.Entreprise;
import tn.gestionprojets.backend.entity.Equipe;
import tn.gestionprojets.backend.entity.Projet;
import tn.gestionprojets.backend.repository.EntrepriseRepository;
import tn.gestionprojets.backend.repository.EquipeRepository;
import tn.gestionprojets.backend.repository.ProjetRepository;
import tn.gestionprojets.backend.service.impl.EquipeServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    @Test
    void assignEquipeToEntrepriseRelieLesDeux() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(entreprise, equipeService.assignEquipeToEntreprise(1L, 2L).getEntreprise());
    }

    @Test
    void assignEquipeToProjetAjouteLeProjet() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertTrue(equipeService.assignEquipeToProjet(1L, 3L).getProjets().contains(projet));
    }
}
