package tn.gestionprojets.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.gestionprojets.backend.dto.EntrepriseRequest;
import tn.gestionprojets.backend.entity.Entreprise;
import tn.gestionprojets.backend.repository.EntrepriseRepository;
import tn.gestionprojets.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntrepriseEnregistreEtRetourneLEntreprise() {
        when(entrepriseRepository.save(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));

        Entreprise entreprise = entrepriseService.addEntreprise(new EntrepriseRequest(null, "Exemple SARL", "Ariana"));

        assertEquals("Exemple SARL", entreprise.getNom());
        assertEquals("Ariana", entreprise.getAdresse());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void getEntrepriseByIdRetourneNullSiInconnue() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprisesRetourneToutesLesEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(new Entreprise(), new Entreprise()));

        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }

    @Test
    void deleteEntrepriseAppelleLeRepository() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }
}
